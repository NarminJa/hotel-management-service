package com.example.hotelserviceroom.entity;

import com.example.hotelserviceroom.enums.RoomStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "hotel_rooms")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class RoomEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private int capacity;
    private int floor;
    @Enumerated(EnumType.STRING)
    private RoomStatus roomStatus;
}
