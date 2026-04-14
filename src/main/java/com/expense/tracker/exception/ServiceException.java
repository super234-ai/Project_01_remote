package com.expense.tracker.exception;

/**
 * 服务层异常类，用于处理业务逻辑异常
 */
public class ServiceException extends RuntimeException {

    /**
     * 构造方法
     * @param message 异常信息
     */
    public ServiceException(String message) {
        super(message);
    }

    /**
     * 构造方法
     * @param message 异常信息
     * @param cause 原始异常
     */
    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}