package org.ex.model;

/**
 * 统一API响应结果
 */
public class ApiResult<T> {

    private boolean success;
    private String message;
    private T data;
    private String token;

    public ApiResult() {
    }

    public ApiResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public ApiResult(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResult<T> success() {
        return new ApiResult<>(true, "操作成功");
    }

    public static <T> ApiResult<T> success(String message) {
        return new ApiResult<>(true, message);
    }

    public static <T> ApiResult<T> success(String message, T data) {
        return new ApiResult<>(true, message, data);
    }

    public static <T> ApiResult<T> success(T data) {
        ApiResult<T> result = new ApiResult<>(true, "操作成功");
        result.setData(data);
        return result;
    }

    public static <T> ApiResult<T> error() {
        return new ApiResult<>(false, "操作失败");
    }

    public static <T> ApiResult<T> error(String message) {
        return new ApiResult<>(false, message);
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}










