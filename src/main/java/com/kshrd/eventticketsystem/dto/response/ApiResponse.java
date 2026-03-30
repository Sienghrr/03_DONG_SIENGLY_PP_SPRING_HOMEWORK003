package com.kshrd.eventticketsystem.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse <T> {
    private boolean status;
    private int code;
    private String message;
    private T payload;
    private PaginationDTO paginationDTO;
    private Instant timestamp;

    public static <T> ApiResponse<T> success(T payload, String message,int code){
        return ApiResponse.<T>builder()
                .status(true)
                .code(code)
                .message(message)
                .payload(payload)
                .timestamp(Instant.now())
                .build();
    }

    public static <T> ApiResponse<T> successWithPagination(T payload, String message, int code, PaginationDTO pagination){
        return ApiResponse.<T>builder()
                .status(true)
                .code(code)
                .message(message)
                .payload(payload)
                .paginationDTO(pagination)
                .timestamp(Instant.now())
                .build();
    }

    public static <T> ApiResponse<T> error (T payload, String message,int code){
        return ApiResponse.<T>builder()
                .status(false)
                .code(code)
                .message(message)
                .timestamp(Instant.now())
                .build();
    }

}
