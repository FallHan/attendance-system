package com.example.attendance.result;

/**
 * 统一响应结果封装类
 * @param <T> 数据类型
 */
public class Result<T> {
    private Integer code;   // 状态码，200表示成功，其他表示失败
    private String msg;     // 响应消息
    private T data;         // 响应数据

    // 无参构造方法
    public Result() {}

    // 全参构造方法
    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // ---------- 静态工厂方法，方便返回 ----------
    // 成功（无数据）
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 成功（带数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 失败（默认500）
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }

    // 失败（自定义状态码）
    public static <T> Result<T> error(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }

    // ---------- getter 和 setter ----------
    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}