package com.CabBookingManagement.BookingCab.service;

import java.time.LocalDate;
import java.util.List;

import com.CabBookingManagement.BookingCab.dto.RideRequestDTO;
import com.CabBookingManagement.BookingCab.dto.RideResponseDTO;

public interface RideService {

	RideResponseDTO createRide(RideRequestDTO dto, String driverEmail);
	
	List<RideResponseDTO> searchRides(
	        String source,
	        String destination,
	        String vehicleType,
	        LocalDate date,
	        Double minPrice,
	        Double maxPrice
	);
	
	List<RideResponseDTO> getAllRides();
	
	RideResponseDTO updateRide(
	        Long rideId,
	        RideRequestDTO dto,
	        String driverEmail);
	
}
