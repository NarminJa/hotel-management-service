package com.example.hotelserviceroom.repository;

import com.example.hotelserviceroom.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository <RoomEntity,Long> {
}
