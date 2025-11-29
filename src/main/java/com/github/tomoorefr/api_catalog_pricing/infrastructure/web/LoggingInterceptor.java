package com.github.tomoorefr.api_catalog_pricing.infrastructure.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);
    private static final String REQUEST_START_TIME = "requestStartTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(REQUEST_START_TIME, System.currentTimeMillis());

        var logMessage = new StringBuilder();
        logMessage.append(request.getMethod()).append(" ")
                .append(request.getRequestURI()).append(" | ")
                .append("step=start");

        logger.info(logMessage.toString());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        long startTime = (long) request.getAttribute(REQUEST_START_TIME);
        long duration = System.currentTimeMillis() - startTime;

        var logMessage = new StringBuilder();
        logMessage.append(request.getMethod()).append(" ")
                .append(request.getRequestURI()).append(" | ")
                .append("step=end").append(" | ")
                .append("Status=").append(response.getStatus()).append(" | ")
                .append("Duration=").append(duration).append("ms");

        logger.info(logMessage.toString());
    }

}
