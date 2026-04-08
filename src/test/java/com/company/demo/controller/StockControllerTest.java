package com.company.demo.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StockControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void reset() throws Exception {
        mockMvc.perform(post("/api/v1/stocks/reset"))
                .andExpect(status().isOk());
    }

    @Test
    void should_return_stock_when_query_by_sku() throws Exception {
        mockMvc.perform(get("/api/v1/stocks/1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.available").value(20));
    }

    @Test
    void should_deduct_success_when_request_valid() throws Exception {
        String body = """
                {
                  \"skuId\": 1001,
                  \"count\": 3,
                  \"requestId\": \"req-http-001\"
                }
                """;

        mockMvc.perform(post("/api/v1/stocks/deduct")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        mockMvc.perform(get("/api/v1/stocks/1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.available").value(17));
    }

    @Test
    void should_return_bad_request_when_param_invalid() throws Exception {
        String body = """
                {
                  \"skuId\": 1001,
                  \"count\": 0,
                  \"requestId\": \"req-http-002\"
                }
                """;

        mockMvc.perform(post("/api/v1/stocks/deduct")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.code").value("INVALID_PARAM"));
    }
}
