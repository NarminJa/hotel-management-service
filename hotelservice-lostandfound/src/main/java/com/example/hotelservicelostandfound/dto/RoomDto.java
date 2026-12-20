package com.example.hotelservicelostandfound.dto;

import lombok.Data;

@Data
public class RoomDto {

    private Long roomId;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private int capacity;
    private int floor;
    private String roomStatus;
}
