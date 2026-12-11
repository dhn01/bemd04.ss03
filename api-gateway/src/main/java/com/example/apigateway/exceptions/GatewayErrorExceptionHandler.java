package com.example.apigateway.exceptions;

import com.example.apigateway.dto.ApiResponseError;
import org.springframework.boot.webflux.error.ErrorWebExceptionHandler;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

import java.net.ConnectException;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.util.concurrent.TimeoutException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GatewayErrorExceptionHandler implements ErrorWebExceptionHandler {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        ServerHttpResponse response = exchange.getResponse();

        if (response.isCommitted()) {
            return Mono.error(ex);
        }

        boolean serviceUnavailable =
                isConnectionError(ex);

        HttpStatus status;
        String error;
        String message;

        if (serviceUnavailable) {
            status = HttpStatus.SERVICE_UNAVAILABLE;
            error = "Service Unavailable";
            message = "Cổng Gateway không thể kết nối tới dịch vụ đích";

        } else if (ex instanceof org.springframework.web.server.ResponseStatusException rse
                && rse.getStatusCode().value() == 404) {

            status = HttpStatus.NOT_FOUND;
            error = "Not Found";
            message = "Đường dẫn API không tồn tại";

        } else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
            error = "Internal Server Error";
            message = "Đã xảy ra lỗi tại Gateway";
        }

        response.setStatusCode(status);
        response.getHeaders().setContentType(
                MediaType.APPLICATION_JSON
        );

        ApiResponseError errorResponse =
                new ApiResponseError(
                        LocalDateTime.now(),
                        status.value(),
                        error,
                        message
                );

        try {
            byte[] bytes = objectMapper.writeValueAsBytes(
                    errorResponse
            );

            DataBuffer buffer =
                    response.bufferFactory().wrap(bytes);

            return response.writeWith(
                    Mono.just(buffer)
            );

        } catch (Exception serializationException) {
            return Mono.error(serializationException);
        }
    }

    private boolean isConnectionError(Throwable ex) {

        Throwable current = ex;

        while (current != null) {

            if (current instanceof ConnectException
                    || current instanceof TimeoutException
                    || current instanceof UnknownHostException
                    || current instanceof org.springframework.web.reactive.function.client.WebClientRequestException) {

                return true;
            }

            current = current.getCause();
        }

        return false;
    }
}
