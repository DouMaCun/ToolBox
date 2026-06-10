package com.toolbox.common;

import lombok.Data;

/**
 * 统一 API 响应体，符合前后端分离项目约定。
 * {@code code} 为 200 表示成功，其他值表示异常码；
 * {@code msg} 为提示信息；{@code data} 为泛型业务数据。
 *
 * @param <T> 业务数据类型
 */
@Data
public class Result<T> {

    private int code;
    private String msg;
    private T data;

    /** 私有构造，仅通过静态工厂方法创建实例 */
    private Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    /** 返回成功响应（带数据）。例如查询单个实体或列表时使用。 */
    public static <T> Result<T> ok(T data) {
        return new Result<>(200, "success", data);
    }

    /** 返回成功响应（无数据体）。如新增、修改、删除操作成功时使用。 */
    public static <T> Result<T> ok() {
        return ok(null);
    }

    /** 返回失败响应，默认错误码 500。如业务校验不通过时使用。 */
    public static <T> Result<T> fail(String msg) {
        return new Result<>(500, msg, null);
    }

    /** 返回失败响应并指定错误码。用于需要区分多种异常类型的场景。 */
    public static <T> Result<T> fail(int code, String msg) {
        return new Result<>(code, msg, null);
    }
}
