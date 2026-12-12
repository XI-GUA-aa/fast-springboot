package com.fast.system.exception;

import com.fast.system.domain.AjaxResult;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 *全局异常处理类
 * 整个系统的消防员
 * 专门负责捕获系统中的异常
 *
 *  举例子：餐厅的后厨发生问题时候，服务员不会告诉顾客 厨师切到手了，而是说菜品需要等一会儿
 */
@Slf4j
@RestControllerAdvice //这是spring框架提供的注解，标识这个类是一个全局异常处理器
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public AjaxResult handleRuntimeException(RuntimeException e){
        //返回给前端一个友好的提示
        log.info("运行时异常:", e);
        return AjaxResult.error(e.getMessage());
    }

    /**
     * 处理exception异常
     * @param e
     * @return
     */
    @ExceptionHandler(Exception.class)
    public AjaxResult handleException(Exception e){
        log.info("系统异常：", e);
        return AjaxResult.error(e.getMessage());
    }
}
