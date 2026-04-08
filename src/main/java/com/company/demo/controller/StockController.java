package com.company.demo.controller;

import com.company.demo.common.Result;
import com.company.demo.dto.DeductStockRequest;
import com.company.demo.dto.StockView;
import com.company.demo.service.StockService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/stocks")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/{skuId}")
    public Result<StockView> query(@PathVariable Long skuId) {
        return Result.success(stockService.queryStock(skuId));
    }

    @PostMapping("/deduct")
    public Result<Void> deduct(@Valid @RequestBody DeductStockRequest request) {
        stockService.deductStock(request.getSkuId(), request.getCount(), request.getRequestId());
        return Result.successMessage("deduct success", null);
    }

    @PostMapping("/reset")
    public Result<Void> reset() {
        stockService.resetDemoStock();
        return Result.successMessage("reset success", null);
    }
}
