package com.example.hotelserviceroom.controller;

import com.example.hotelserviceroom.dto.RoomDto;
import com.example.hotelserviceroom.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @PatchMapping("/{roomId}/maintenance")
    public RoomDto markRoomForMaintenance(@PathVariable Long roomId) {
        return roomService.markRoomForMaintenance(roomId);
    }

    @PatchMapping("/{roomId}/available")
    public RoomDto markRoomAsAvailable(@PathVariable Long roomId) {
        return roomService.markRoomAsAvailable(roomId);

    }

    @GetMapping("/{roomId}")
    public RoomDto getRoomById(@PathVariable Long roomId) {
        return roomService.getRoomById(roomId);
    }


}
