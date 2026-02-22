package com.taskflow.exception;


import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.context.annotation.Configuration;

import java.lang.reflect.Method;

/**
 * For async methods, we use AsyncUncaughtExceptionHandler
 * because controller advice does not catch exceptions thrown in separate threads.
 */

@Slf4j
@Configuration
public class CustomAsyncExceptionHandler extends Throwable
        implements AsyncUncaughtExceptionHandler {

    @Override
    public void handleUncaughtException(
            Throwable ex,
            Method method,
            Object... params) {

        log.error("Async exception in method: {}", method.getName());
        log.error("Exception type: {}", ex.getClass().getSimpleName());
        log.error("Message: {}", ex.getMessage());
    }
}
