package com.company.demo.common;

public record Result<T>(boolean success, String code, String message, T data) {
    public static <T> Result<T> success(T data) {
        return new Result<>(true, "SUCCESS", "ok", data);
    }

    public static <T> Result<T> successMessage(String message, T data) {
        return new Result<>(true, "SUCCESS", message, data);
    }

    public static <T> Result<T> fail(String code, String message) {
        return new Result<>(false, code, message, null);
    }
}
