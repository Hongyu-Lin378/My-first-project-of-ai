package com.example.travejava.vo;

import lombok.Data;

@Data
public class Result<T> {
    private Integer code;
    private boolean success;
    private String message;
    private T data;
    private String error;
    private String rawResponse;
    public static <T> Result<T> ok() {
      Result<T> result=new Result<T>();
      result.setCode(200);
      result.setSuccess(true);
      result.setMessage("success");
      return result;
    }
    public static <T> Result<T> ok(T Data) {
        Result<T> result =ok();
        result.setData(Data);
        return result;
    }
    public static <T> Result<T> fail() {
        Result<T> result=new Result<T>();
        result.setCode(500);
        result.setSuccess(false);
        result.setMessage("fail");
        return result;
    }
    public static <T> Result<T> fail(Integer code, String message) {
        Result<T> result =fail();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
    public static <T> Result<T> error(String error, String rawResponse) {
        Result<T> result =new Result<T>();
        result.setError(error);
        result.setRawResponse(rawResponse);
        result.setSuccess(false);
        return result;
    }
}
