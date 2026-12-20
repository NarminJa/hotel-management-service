package com.example.hotelservicebooking.exception;

public class DuplicatedBookingException extends RuntimeException {
    public DuplicatedBookingException(String message) {
        super(message);
    }
}
