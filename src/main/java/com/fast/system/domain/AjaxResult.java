package com.fast.system.domain;

import java.util.HashMap;

/**
 * 统一封装接口返回结果，包含状态码、提示消息和可选的数据。
 */
public class AjaxResult extends HashMap<String, Object> {

    /**
     * 创建一个空的返回结果对象。
     */
    public AjaxResult() {
    }

    /**
     * 创建一个包含状态码和提示消息的返回结果对象。
     *
     * @param code    业务状态码
     * @param message 返回提示消息
     */
    public AjaxResult(int code, String message) {
        super.put("code", code);
        super.put("message", message);
    }

    /**
     * 创建一个包含状态码、提示消息和数据的返回结果对象。
     * 当 data 为 null 时，不添加 data 字段。
     *
     * @param code    业务状态码
     * @param message 返回提示消息
     * @param data    返回的数据
     */
    public AjaxResult(int code, String message, Object data) {
        super.put("code", code);
        super.put("message", message);
        if (data != null) {
            super.put("data", data);
        }
    }

    /**
     * 创建一个成功结果。
     *
     * @param message 返回提示消息
     * @param data    返回的数据
     * @return 成功结果对象
     */
    public static AjaxResult success(String message, Object data) {
        return new AjaxResult(200, message, data);
    }

    /**
     * 创建默认成功结果，提示消息为“操作成功”，不包含数据。
     *
     * @return 成功结果对象
     */
    public static AjaxResult success() {
        return success("操作成功", null);
    }

    /**
     * 创建一个带数据的成功结果，提示消息为“操作成功”。
     *
     * @param data 返回的数据
     * @return 成功结果对象
     */
    public static AjaxResult success(Object data) {
        return success("操作成功", data);
    }

    /**
     * 创建一个带自定义提示消息的成功结果，不包含数据。
     *
     * @param message 返回提示消息
     * @return 成功结果对象
     */
    public static AjaxResult success(String message) {
        return success(message, null);
    }

    /**
     * 创建默认失败结果，提示消息为“操作失败”。
     *
     * @return 失败结果对象
     */
    public static AjaxResult error() {
        return error("操作失败");
    }

    /**
     * 创建一个带自定义提示消息的失败结果，不包含数据。
     *
     * @param message 返回提示消息
     * @return 失败结果对象
     */
    public static AjaxResult error(String message) {
        return error(message, null);
    }

    /**
     * 创建一个带自定义提示消息和数据的失败结果。
     *
     * @param message 返回提示消息
     * @param data    返回的数据
     * @return 失败结果对象
     */
    public static AjaxResult error(String message, Object data) {
        return new AjaxResult(500, message, data);
    }

    /**
     * 创建一个使用自定义状态码和提示消息的失败结果。
     *
     * @param code    业务状态码
     * @param message 返回提示消息
     * @return 失败结果对象
     */
    public static AjaxResult error(int code, String message) {
        return new AjaxResult(code, message);
    }
}
