package com.example.hotelserviceroom.service;

import com.example.hotelserviceroom.dto.RoomDto;
import com.example.hotelserviceroom.entity.RoomEntity;
import com.example.hotelserviceroom.enums.RoomStatus;
import com.example.hotelserviceroom.exception.RoomNotAvailable;
import com.example.hotelserviceroom.exception.RoomNotFound;
import com.example.hotelserviceroom.mapper.RoomMapper;
import com.example.hotelserviceroom.repository.RoomRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomService {
    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;

    public RoomDto markRoomForMaintenance(Long roomId) {
        log.info("ActionLog.markRoomForMaintenance.start: RoomId: {}", roomId);
        RoomEntity room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RoomNotFound("Room not found"));
        if (room.getRoomStatus() == RoomStatus.OCCUPIED) {
            log.error("ActionLog.markRoomForMaintenance: RoomId: {} is already occupied. Room can not be marked for maintenance", roomId);
            throw new RoomNotAvailable("Room is already occupied. Room can not be marked for maintenance");
        }
        room.setRoomStatus(RoomStatus.MAINTENANCE);
        log.info("ActionLog.markRoomForMaintenance.end: RoomId: {}", roomId);
        return roomMapper.toRoomDto(roomRepository.save(room));

    }

    public RoomDto markRoomAsAvailable(Long roomId) {
        log.info("ActionLog.markRoomAsAvailable.start: RoomId: {}", roomId);
        RoomEntity room =roomRepository.findById(roomId).orElseThrow(() -> new RoomNotFound("Room not found"));

        if (room.getRoomStatus()== RoomStatus.MAINTENANCE) {
            room.setRoomStatus(RoomStatus.AVAILABLE);
        } else {
            log.error("ActionLog.markRoomAsAvailable: RoomId: {} is not available. Room can not be marked as available", roomId);
            throw new RoomNotAvailable("Room is not available");
        }
        log.info("ActionLog.markRoomAsAvailable.end: RoomId: {}", roomId);
        System.out.println("Room with id: " + roomId + " is marked as available");
        return roomMapper.toRoomDto(roomRepository.save(room));
    }

    public RoomDto getRoomById(Long roomId) {
        RoomEntity room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RoomNotFound("Room not found"));

        return roomMapper.toRoomDto(room);
    }




}
