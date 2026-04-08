package com.company.demo.repository;

import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryStockRepository implements StockRepository {

    private final ConcurrentHashMap<Long, Integer> stockMap = new ConcurrentHashMap<>();

    @Override
    public Optional<Integer> findAvailableBySkuId(Long skuId) {
        return Optional.ofNullable(stockMap.get(skuId));
    }

    @Override
    public int deduct(Long skuId, int count) {
        Integer current = stockMap.get(skuId);
        if (current == null) {
            return -1;
        }
        int remaining = current - count;
        stockMap.put(skuId, remaining);
        return remaining;
    }

    @Override
    public void reset(Map<Long, Integer> snapshot) {
        stockMap.clear();
        stockMap.putAll(snapshot);
    }
}
