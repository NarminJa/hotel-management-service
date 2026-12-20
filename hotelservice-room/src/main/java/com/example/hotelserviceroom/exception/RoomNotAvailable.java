package com.example.hotelserviceroom.exception;

public class RoomNotAvailable extends RuntimeException {
    public RoomNotAvailable(String message) {
        super(message);
    }
}
