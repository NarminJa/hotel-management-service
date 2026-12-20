package com.example.hotelserviceroom.mapper;

import com.example.hotelserviceroom.dto.RoomDto;
import com.example.hotelserviceroom.entity.RoomEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    @Mapping(target = "id", source = "roomId")
    RoomDto toRoomDto(RoomEntity roomEntity);
}
