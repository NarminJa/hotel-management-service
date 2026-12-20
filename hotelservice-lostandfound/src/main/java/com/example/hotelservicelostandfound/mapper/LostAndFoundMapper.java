package com.example.hotelservicelostandfound.mapper;


import com.example.hotelservicelostandfound.dto.LostAndFoundDto;
import com.example.hotelservicelostandfound.entity.LostAndFoundEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface LostAndFoundMapper {
    LostAndFoundEntity toEntity(LostAndFoundDto lostAndFoundDto);
    LostAndFoundDto toDto(LostAndFoundEntity lostAndFoundEntity);

}
