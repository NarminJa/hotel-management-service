package com.example.hotelserviceroom.controller;

import com.example.hotelserviceroom.exception.ExceptionsConstants;
import com.example.hotelserviceroom.exception.GeneralExceptionResponse;
import com.example.hotelserviceroom.exception.RoomNotAvailable;
import com.example.hotelserviceroom.exception.RoomNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GeneralExceptionController {
    @ExceptionHandler(RoomNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleRoomNotFoundException(RoomNotFound ex) {
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionsConstants.ROOM_NOT_FOUND);
    }

    @ExceptionHandler(RoomNotAvailable.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralExceptionResponse handleRoomNotAvailableException(RoomNotAvailable ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionsConstants.ROOM_NOT_AVAILABLE);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public GeneralExceptionResponse handleGeneralException(Exception ex){
        return new GeneralExceptionResponse(ex.getMessage(), "GENERAL_EXCEPTION");
    }
}
