package com.example.hotelserviceroom.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GeneralExceptionResponse {
    private String message;
    private String code;
}
