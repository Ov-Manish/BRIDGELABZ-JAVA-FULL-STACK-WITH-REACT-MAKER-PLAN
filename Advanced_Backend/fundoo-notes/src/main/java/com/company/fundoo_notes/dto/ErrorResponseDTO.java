package com.company.fundoo_notes.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponseDTO {
    private boolean success;
    private int statusCode;
    private String message;
    private String path;
    private String timestamp;

//    All @Valid Authorization List
    private Map<String, String> validationErrors;
}
