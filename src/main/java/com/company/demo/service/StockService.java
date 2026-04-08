package com.company.demo.service;

import com.company.demo.dto.StockView;

public interface StockService {
    void deductStock(Long skuId, Integer count, String requestId);

    StockView queryStock(Long skuId);

    void resetDemoStock();
}
