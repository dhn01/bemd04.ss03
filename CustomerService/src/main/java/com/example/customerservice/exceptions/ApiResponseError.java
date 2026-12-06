package com.example.customerservice.exceptions;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ApiResponseError<T> {

    private LocalDateTime timestamp;

    private int status;

    private T error;

    private String message;

    public static <T> ApiResponseError<T> createError(int status, T error, String message) {
        return ApiResponseError.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(status)
                .error(error)
                .message(message)
                .build();
    }
}