package com.grandvista.bookingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grandvista.bookingservice.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}