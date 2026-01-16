package com.example.dormitory.handler;

import com.example.dormitory.common.ResponseResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 处理所有异常
    @ExceptionHandler(Exception.class)
    public ResponseResult<String> handleException(Exception e) {
        // 记录异常日志
        e.printStackTrace();
            if (e instanceof IllegalArgumentException) {
            return ResponseResult.error(400, "参数异常：" + e.getMessage());
        }else if (e instanceof NullPointerException) {
            return ResponseResult.error(400, "空指针异常：" + e.getMessage());
        }else if (e instanceof RuntimeException) {
            return ResponseResult.error(400, "运行时异常：" + e.getMessage());
        }else if (e instanceof Exception) {
            return ResponseResult.error(500, "系统异常：" + e.getMessage());
        }else if (e instanceof SecurityException) {
            return ResponseResult.error(403, "安全异常：" + e.getMessage());
        }else{
               return ResponseResult.error(500, "系统异常：" + e.getMessage());

        }
  
    }

    // 可以根据需要添加更多特定异常的处理方法
    // 例如：@ExceptionHandler(NullPointerException.class) 处理空指针异常
    //       @ExceptionHandler(IllegalArgumentException.class) 处理参数非法异常
}