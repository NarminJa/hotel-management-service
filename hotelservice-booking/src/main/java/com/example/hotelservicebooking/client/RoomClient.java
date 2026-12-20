package com.example.hotelservicebooking.client;

import com.example.hotelservicebooking.dto.RoomDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="hotelservice-room", url="http://localhost:8081")
public interface RoomClient {

    @GetMapping("api/rooms/{roomId}")
    RoomDto getRoomById(@PathVariable("roomId") Long roomId);

}
