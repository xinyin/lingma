package com.company.demo.service.impl;

import com.company.demo.common.BizException;
import com.company.demo.common.ErrorCode;
import com.company.demo.dto.StockView;
import com.company.demo.infra.RedisLockTemplate;
import com.company.demo.repository.StockRepository;
import com.company.demo.service.StockService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class StockServiceImpl implements StockService {

    private static final Logger log = LoggerFactory.getLogger(StockServiceImpl.class);
    private static final Map<Long, Integer> DEMO_STOCK = Map.of(1001L, 20, 1002L, 5, 1003L, 0);

    private final StockRepository stockRepository;
    private final RedisLockTemplate redisLockTemplate;

    public StockServiceImpl(StockRepository stockRepository, RedisLockTemplate redisLockTemplate) {
        this.stockRepository = stockRepository;
        this.redisLockTemplate = redisLockTemplate;
    }

    @Override
    public void deductStock(Long skuId, Integer count, String requestId) {
        if (skuId == null || count == null || count <= 0 || requestId == null || requestId.isBlank()) {
            throw new BizException(ErrorCode.INVALID_PARAM);
        }

        String lockKey = "stock:deduct:" + skuId;
        boolean locked = redisLockTemplate.tryLock(lockKey);
        if (!locked) {
            throw new BizException(ErrorCode.LOCK_ACQUIRE_FAILED);
        }

        try {
            int available = stockRepository.findAvailableBySkuId(skuId)
                    .orElseThrow(() -> new BizException(ErrorCode.SKU_NOT_FOUND));

            if (available < count) {
                throw new BizException(ErrorCode.STOCK_NOT_ENOUGH,
                        "库存不足，skuId=" + skuId + ", available=" + available + ", count=" + count);
            }

            int remain = stockRepository.deduct(skuId, count);
            log.info("[AUDIT] requestId={}, action=DEDUCT_STOCK, skuId={}, count={}, remain={}",
                    requestId, skuId, count, remain);
        } catch (BizException ex) {
            log.error("[AUDIT] requestId={}, action=DEDUCT_STOCK_FAILED, skuId={}, count={}, code={}, msg={}",
                    requestId, skuId, count, ex.getCode(), ex.getMessage());
            throw ex;
        } finally {
            redisLockTemplate.unlock(lockKey);
        }
    }

    @Override
    public StockView queryStock(Long skuId) {
        Integer available = stockRepository.findAvailableBySkuId(skuId)
                .orElseThrow(() -> new BizException(ErrorCode.SKU_NOT_FOUND));
        return new StockView(skuId, available);
    }

    @Override
    public void resetDemoStock() {
        stockRepository.reset(DEMO_STOCK);
        log.info("[AUDIT] action=RESET_DEMO_STOCK, snapshot={}", DEMO_STOCK);
    }
}
