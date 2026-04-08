package com.company.demo.repository;

import java.util.Map;
import java.util.Optional;

public interface StockRepository {
    Optional<Integer> findAvailableBySkuId(Long skuId);

    int deduct(Long skuId, int count);

    void reset(Map<Long, Integer> snapshot);
}
