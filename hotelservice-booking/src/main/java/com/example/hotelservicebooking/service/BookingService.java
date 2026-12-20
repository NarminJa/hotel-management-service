package com.example.hotelservicebooking.service;

import com.example.hotelservicebooking.client.RoomClient;
import com.example.hotelservicebooking.dto.BookingDto;
import com.example.hotelservicebooking.dto.RoomDto;
import com.example.hotelservicebooking.entity.BookingEntity;
import com.example.hotelservicebooking.enums.BookingStatus;
import com.example.hotelservicebooking.exception.BookingNotFound;
import com.example.hotelservicebooking.exception.InvalidBookingException;
import com.example.hotelservicebooking.mapper.BookingMapper;
import com.example.hotelservicebooking.repository.BookingRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Locale.filter;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomClient roomClient;
    private final BookingMapper bookingMapper;

    public BookingEntity bookRoom(BookingDto booking) {
        RoomDto room;

        try {
            room = roomClient.getRoomById(booking.getRoomId());
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found");
        }

        if (room == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Room not found"
            );
        }

        if (!"AVAILABLE".equals(room.getRoomStatus())) {
            throw new InvalidBookingException("Room is not available");
        }

        if (booking.getNumberOfGuests() > room.getCapacity()) {
            throw new InvalidBookingException("Room capacity is not enough");
        }

        if (booking.getCheckInDate().isAfter(booking.getCheckOutDate())) {
            throw new InvalidBookingException("Check in date cannot be after check out date");
        }

        if (booking.getCheckInDate().isBefore(LocalDate.now())){
            throw new InvalidBookingException("Check in date cannot be in the past");
        }
        BookingEntity bookings = bookingMapper.toBookingEntity(booking);

        bookings.setBookingStatus(BookingStatus.BOOKED);
        return bookingRepository.save(bookings);

    }

    public BookingDto getBookingID (Long bookingId){
        BookingEntity booking=bookingRepository.findById(bookingId).orElseThrow(()-> new BookingNotFound( "Booking not found"));

        return bookingMapper.toBookingDto(booking);
    }

    public List<BookingDto> getAllBookings(String customerEmail,
                                              String customerFirstName,
                                              String customerLastName,
                                              Long roomId,
                                              BookingStatus status,
                                              LocalDate checkInDate,
                                              LocalDate checkOutDate){
        return bookingRepository.findAll().stream()
                .filter(b->customerEmail==null || customerEmail.equalsIgnoreCase(b.getEmail()))
                .filter(b->customerFirstName==null || customerFirstName.equalsIgnoreCase(b.getName()))
                .filter(b->customerLastName==null || customerLastName.equalsIgnoreCase(b.getLastName()))
                .filter(b -> roomId == null ||
                        roomId.equals(b.getRoomId()))

                .filter(b -> status == null ||
                        b.getBookingStatus() == status)

                .filter(b -> checkInDate == null ||
                        checkInDate.equals(b.getCheckInDate().atStartOfDay().toLocalDate()))

                .filter(b -> checkOutDate == null ||
                        checkOutDate.equals(b.getCheckOutDate().atStartOfDay().toLocalDate()))

                .map(bookingMapper::toBookingDto)

                .collect(Collectors.toList());

    }




    public BookingDto cancelBooking(Long bookingId){
        BookingEntity booking=bookingRepository.findById(bookingId).orElseThrow(()-> new BookingNotFound( "Booking not found"));
        if (booking.getBookingStatus()==BookingStatus.CHECKED_OUT){
            throw new InvalidBookingException("Booking is already checked out");
        }
        if (booking.getBookingStatus()==BookingStatus.CANCELLED){
            throw new InvalidBookingException("Booking is already cancelled");
        }
        booking.setBookingStatus(BookingStatus.CANCELLED);

        RoomDto  room=roomClient.getRoomById(booking.getRoomId());

        if (room.getRoomStatus()=="MAINTENANCE"){
            throw new InvalidBookingException("Room is under maintenance");
        }
        room.setRoomStatus("AVAILABLE");
        return bookingMapper.toBookingDto(bookingRepository.save(booking));
    }

    public BookingDto assignCustomerToRoom(Long id){
        BookingEntity booking=bookingRepository.findById(id).orElseThrow(()-> new BookingNotFound( "Booking not found"));

        if (booking.getBookingStatus()!=BookingStatus.CHECKED_OUT){
            throw new InvalidBookingException("Booking is not booked");
        }

        if (booking.getCheckInDate().isAfter(LocalDate.now())){
            throw new InvalidBookingException("Check in date cannot be in the future");
        }

        RoomDto room=roomClient.getRoomById(booking.getRoomId());
        if (room.getRoomStatus()=="MAINTENANCE"){
            throw new InvalidBookingException("Room is under maintenance");
        }
        booking.setBookingStatus(BookingStatus.CHECKED_IN);
        room.setRoomStatus("OCCUPIED");
        return bookingMapper.toBookingDto(bookingRepository.save(booking));
    }

    public BookingDto checkOutCustomerFromRoom(Long id){
        BookingEntity booking=bookingRepository.findById(id).orElseThrow(()-> new BookingNotFound( "Booking not found"));
        if (booking.getBookingStatus()!=BookingStatus.CHECKED_IN){
            throw new InvalidBookingException("Booking is not checked in");
        }
        RoomDto room=roomClient.getRoomById(booking.getRoomId());
        room.setRoomStatus("AVAILABLE");
        booking.setBookingStatus(BookingStatus.CHECKED_OUT);
        return bookingMapper.toBookingDto(bookingRepository.save(booking));
    }

}
