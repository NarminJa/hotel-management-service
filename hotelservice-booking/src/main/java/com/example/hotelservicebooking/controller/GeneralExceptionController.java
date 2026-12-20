package com.example.hotelservicebooking.controller;

import com.example.hotelservicebooking.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GeneralExceptionController {

    @ExceptionHandler(BookingNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleBookingNotFound(BookingNotFound ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.BOOKING_NOT_FOUND);
    }

    @ExceptionHandler(DuplicatedBookingException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleDuplicatedBookingException(DuplicatedBookingException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.DUPLICATED_BOOKING);
    }

    @ExceptionHandler(InvalidBookingException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralExceptionResponse handleInvalidBookingException(InvalidBookingException ex){
        return new GeneralExceptionResponse(ex.getMessage(), ExceptionConstants.INVALID_BOOKING);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public GeneralExceptionResponse handleGeneralException(Exception ex){
        return new GeneralExceptionResponse(ex.getMessage(), "GENERAL_EXCEPTION");
    }


}
