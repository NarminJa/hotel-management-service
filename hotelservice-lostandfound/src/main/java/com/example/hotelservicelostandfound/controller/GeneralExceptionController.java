package com.example.hotelservicelostandfound.controller;

import com.example.hotelservicelostandfound.exception.ExceptionConstant;
import com.example.hotelservicelostandfound.exception.GeneralExceptionResponse;
import com.example.hotelservicelostandfound.exception.LostAndFoundReportNotFoundException;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GeneralExceptionController {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleLostAndFoundReportException(LostAndFoundReportNotFoundException ex) {
        return new GeneralExceptionResponse(ex.getMessage(),ExceptionConstant.REPORT_NOT_FOUND);
    }
}
