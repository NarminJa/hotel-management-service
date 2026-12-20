package com.example.hotelservicebooking.mapper;

import com.example.hotelservicebooking.dto.BookingDto;
import com.example.hotelservicebooking.entity.BookingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")

public interface BookingMapper {
    @Mapping(target = "bookingStatus", ignore = true)
    BookingEntity toBookingEntity(BookingDto bookingDto);
    BookingDto toBookingDto(BookingEntity bookingEntity);

}
