package com.company.demo.service;

import com.company.demo.common.BizException;
import com.company.demo.common.ErrorCode;
import com.company.demo.dto.StockView;
import com.company.demo.infra.LocalRedisLockTemplate;
import com.company.demo.repository.InMemoryStockRepository;
import com.company.demo.service.impl.StockServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StockServiceTest {

    private StockService stockService;

    @BeforeEach
    void setUp() {
        stockService = new StockServiceImpl(new InMemoryStockRepository(), new LocalRedisLockTemplate());
        stockService.resetDemoStock();
    }

    @Test
    void should_deduct_success_when_stock_enough() {
        stockService.deductStock(1001L, 2, "req-001");
        StockView stockView = stockService.queryStock(1001L);
        assertEquals(18, stockView.available());
    }

    @Test
    void should_throw_stock_not_enough_when_inventory_insufficient() {
        BizException ex = assertThrows(BizException.class,
                () -> stockService.deductStock(1002L, 10, "req-002"));
        assertEquals(ErrorCode.STOCK_NOT_ENOUGH.code(), ex.getCode());
    }

    @Test
    void should_throw_invalid_param_when_count_illegal() {
        BizException ex = assertThrows(BizException.class,
                () -> stockService.deductStock(1001L, 0, "req-003"));
        assertEquals(ErrorCode.INVALID_PARAM.code(), ex.getCode());
    }
}
