package com.CabBookingManagement.BookingCab.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CabBookingManagement.BookingCab.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long>{

}
