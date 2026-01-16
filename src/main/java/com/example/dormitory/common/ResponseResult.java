package com.example.dormitory.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一响应结果类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseResult<T> {
    
    /**
     * 状态码（主要使用这个字段）
     */
    private Integer code;
    
    /**
     * 状态码（兼容前端拦截器的status字段检查）
     */
    private Integer status;
    
    /**
     * 响应消息
     */
    private String message;
    
    /**
     * 响应数据
     */
    private T data;
    
    // 成功响应
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(200, 200, "success", data);
    }

    public static <T> ResponseResult<T> success(String message, T data) {
        return new ResponseResult<>(200, 200, message, data);
    }
    
    /**
     * 成功响应（无数据）
     */
    public static <T> ResponseResult<T> success() {
        return new ResponseResult<>(200, 200, "操作成功", null);
    }
    
    /**
     * 成功响应（仅消息）
     */
    public static <T> ResponseResult<T> successWithMessage(String message) {
        return new ResponseResult<>(200, 200, message, null);
    }

    // 失败响应
    public static <T> ResponseResult<T> error(Integer code, String message) {
        return new ResponseResult<>(code, code, message, null);
    }

    public static <T> ResponseResult<T> error(String message) {
        return new ResponseResult<>(500, 500, message, null);
    }
    
    /**
     * 未授权响应（状态码308）
     */
    public static <T> ResponseResult<T> unauthorized() {
        return new ResponseResult<>(308, 308, "系统未授权！", null);
    }
    
    /**
     * 参数错误响应（状态码400）
     */
    public static <T> ResponseResult<T> badRequest(String message) {
        return new ResponseResult<>(400, 400, message, null);
    }
    
    /**
     * Token失效响应（状态码500）
     */
    public static <T> ResponseResult<T> tokenExpired() {
        return new ResponseResult<>(500, 500, "token失效或已经过期", null);
    }
}