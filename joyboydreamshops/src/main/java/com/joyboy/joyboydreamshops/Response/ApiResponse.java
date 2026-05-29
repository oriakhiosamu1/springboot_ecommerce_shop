package com.joyboy.joyboydreamshops.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponse {
    private String message;
    private Object data;

    public static ApiResponse of(String message, Object data) {
        return new ApiResponse(message, data);
    }
}