package com.example.hotelservicebooking.repository;

import com.example.hotelservicebooking.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<BookingEntity,Long> {


}
