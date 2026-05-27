package com.ds.ai.dsx.common.result;

import lombok.Data;
import org.springframework.http.HttpStatus;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
@Data
public class Result<T> {

    private Integer code;

    private String message;

    private T data;

    public Result() {

    }

    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(HttpStatus.OK.value(), HttpStatus.OK.getReasonPhrase(), data);
    }

}
