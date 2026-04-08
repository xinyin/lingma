package com.company.demo.config;

import com.company.demo.service.StockService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner loadDemoData(StockService stockService) {
        return args -> stockService.resetDemoStock();
    }
}
