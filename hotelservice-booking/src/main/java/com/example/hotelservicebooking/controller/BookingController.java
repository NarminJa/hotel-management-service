package com.example.hotelservicebooking.controller;

import com.example.hotelservicebooking.dto.BookingDto;
import com.example.hotelservicebooking.entity.BookingEntity;
import com.example.hotelservicebooking.enums.BookingStatus;
import com.example.hotelservicebooking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    public BookingEntity bookRoom(@RequestBody BookingDto booking){
        return bookingService.bookRoom(booking);
    }

    @GetMapping("/{id}")
    public BookingDto getBookingById(@PathVariable Long id){
        return bookingService.getBookingID(id);
    }

    @GetMapping
    public List<BookingDto> getAllBookings(
            @RequestParam(required = false) String customerEmail,
            @RequestParam(required = false) String customerFirstName,
            @RequestParam(required = false) String customerLastName,
            @RequestParam(required = false) Long roomId,
            @RequestParam(required = false) BookingStatus status,
            @RequestParam(required = false) LocalDate checkInDate,
            @RequestParam(required = false) LocalDate checkOutDate) {

        return bookingService.getAllBookings(
                customerEmail,
                customerFirstName,
                customerLastName,
                roomId,
                status,
                checkInDate,
                checkOutDate
        );
    }


    @PatchMapping("/{id}/cancel")
    public BookingDto cancelBooking(@PathVariable Long id){
        return bookingService.cancelBooking(id);
    }

    @PatchMapping("/{id}/check-in")
    public BookingDto assignCustomerToRoom(@PathVariable Long id){
        return bookingService.assignCustomerToRoom(id);
    }

    @PatchMapping("/{id}/check-out")
    public BookingDto checkOutCustomerFromRoom(@PathVariable Long id){
        return bookingService.checkOutCustomerFromRoom(id);
    }
}
