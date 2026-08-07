package com.jiege.demo.exception;

import com.jiege.demo.common.ErrorCodeEnum;
import com.jiege.demo.common.Result;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * 处理 @RequestBody 参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<String> handleValidationException(MethodArgumentNotValidException e) {
        String message =
                e.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage();
        return Result.validateError(message);
    }
    /**
     * 处理资源异常
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public Result<String> handleNoResourceFoundException(
            NoResourceFoundException e
    ){
        return Result.error("资源不存在");
    }
    /**
     * 业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result<?> handleBusinessException(
            BusinessException e
    ){

        return Result.error(e.getCode(),
                e.getMessage()
        );

    }

    /**
     * 未知异常
     */
    @ExceptionHandler(Exception.class)
    public Result<String> handleException(
            Exception e
    ){

        e.printStackTrace();


        return Result.error(
                ErrorCodeEnum.SYSTEM_ERROR.getCode(),
                ErrorCodeEnum.SYSTEM_ERROR.getMessage()
        );

    }
}
