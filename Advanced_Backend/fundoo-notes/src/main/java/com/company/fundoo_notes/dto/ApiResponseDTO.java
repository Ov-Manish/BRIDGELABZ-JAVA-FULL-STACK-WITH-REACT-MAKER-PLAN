package com.company.fundoo_notes.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseDTO<T>{

    private boolean success;
    private String message;
    private T data;

    public static <T> ApiResponseDTO<T> success(String message , T data){
        return ApiResponseDTO.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponseDTO<T> success(String message){
        return ApiResponseDTO.<T>builder()
                .success(true)
                .message(message)
                .build();
    }
}
