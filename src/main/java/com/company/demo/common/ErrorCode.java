package com.company.demo.common;

public enum ErrorCode {
    INVALID_PARAM("INVALID_PARAM", "请求参数不合法"),
    SKU_NOT_FOUND("SKU_NOT_FOUND", "SKU不存在"),
    STOCK_NOT_ENOUGH("STOCK_NOT_ENOUGH", "库存不足"),
    LOCK_ACQUIRE_FAILED("LOCK_ACQUIRE_FAILED", "获取分布式锁失败"),
    SYSTEM_ERROR("SYSTEM_ERROR", "系统异常");

    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String code() {
        return code;
    }

    public String message() {
        return message;
    }
}
