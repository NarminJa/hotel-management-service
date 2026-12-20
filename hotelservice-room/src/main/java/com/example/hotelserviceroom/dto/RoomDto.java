package com.example.hotelserviceroom.dto;

import com.example.hotelserviceroom.enums.RoomStatus;
import lombok.Data;

@Data
public class RoomDto {
    private Long Id;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private int capacity;
    private int floor;
    private RoomStatus roomStatus;
}
