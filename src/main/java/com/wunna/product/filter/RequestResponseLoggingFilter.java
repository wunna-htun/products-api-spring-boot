package com.wunna.product.filter;



import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;



@Component

public class RequestResponseLoggingFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {


        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        ContentCachingRequestWrapper requestWrapper = new ContentCachingRequestWrapper(httpRequest, 1024 * 1024);
        ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(httpResponse);


        long startTime = System.currentTimeMillis();

        chain.doFilter(requestWrapper, responseWrapper);

        long duration = System.currentTimeMillis() - startTime;

        logRequestDetails(requestWrapper, duration);
        logResponseDetails(responseWrapper, duration);

        responseWrapper.copyBodyToResponse();
    }

    private void logRequestDetails(ContentCachingRequestWrapper request, long duration) {
        String requestBody = new String(request.getContentAsByteArray(), StandardCharsets.UTF_8);

        log.info("========== REQUEST ==========");
        log.info("Method: {}", request.getMethod());
        log.info("URI: {}", request.getRequestURI());
        log.info("Query String: {}", request.getQueryString());
        log.info("Request Body: {}", requestBody.isEmpty() ? "Empty" : requestBody);
        log.info("Duration: {} ms", duration);
        log.info("============================");
    }

    private void logResponseDetails(ContentCachingResponseWrapper response, long duration) {
        String responseBody = new String(response.getContentAsByteArray(), StandardCharsets.UTF_8);

        log.info("========== RESPONSE ==========");
        log.info("Status: {}", response.getStatus());
        log.info("Response Body: {}", responseBody.isEmpty() ? "Empty" : responseBody);
        log.info("Duration: {} ms", duration);
        log.info("=============================");
    }
}
