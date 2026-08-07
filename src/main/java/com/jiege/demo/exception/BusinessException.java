package com.jiege.demo.exception;

import com.jiege.demo.common.ErrorCodeEnum;
import lombok.Getter;
import org.springframework.web.bind.annotation.RestControllerAdvice;
/**
 * 业务异常
 */
@Getter
public class BusinessException extends RuntimeException{
    /**
     * 错误码
     */
    private Integer code;


    /**
     * 错误信息
     */
    private String message;



    public BusinessException(String message){

        super(message);

        this.code = 500;

        this.message = message;

    }

    public BusinessException(
            ErrorCodeEnum errorCode
    ){

        super(
                errorCode.getMessage()
        );

        this.code =
                errorCode.getCode();
        this.message =
                errorCode.getMessage();

    }

    public BusinessException(
            Integer code,
            String message
    ){

        super(message);

        this.code = code;

        this.message = message;

    }
}

