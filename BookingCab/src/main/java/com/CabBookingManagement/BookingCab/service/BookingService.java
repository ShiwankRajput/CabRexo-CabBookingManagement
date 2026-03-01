package com.CabBookingManagement.BookingCab.service;

import com.CabBookingManagement.BookingCab.dto.BookingResponseDTO;

public interface BookingService {

	 BookingResponseDTO requestBooking(
	            Long rideId,
	            String passengerEmail);

	 BookingResponseDTO approveBooking(
	           	Long bookingId,
	            String driverEmail);

	 BookingResponseDTO rejectBooking(
	            Long bookingId,
	            String driverEmail);
	
}
