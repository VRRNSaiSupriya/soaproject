package com.grandvista.bookingservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.grandvista.bookingservice.entity.Booking;
import com.grandvista.bookingservice.repository.BookingRepository;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {

        booking.setStatus("PENDING");

        return bookingRepository.save(booking);
    }

    @GetMapping
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable Long id) {

        return bookingRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Booking not found"));
    }
}