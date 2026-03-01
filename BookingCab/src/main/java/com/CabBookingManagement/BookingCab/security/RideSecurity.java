package com.CabBookingManagement.BookingCab.security;

import org.springframework.stereotype.Component;

import com.CabBookingManagement.BookingCab.entity.Ride;
import com.CabBookingManagement.BookingCab.repository.RideRepository;

@Component
public class RideSecurity {

	private RideRepository rideRepository;
	
	public RideSecurity(RideRepository rideRepository) {
		this.rideRepository = rideRepository;
	}
	
	public boolean isOwner(Long rideId, String email) {
		
		Ride ride = rideRepository.findById(rideId).orElse(null);
		
		return (ride != null) && (ride.getDriver().getEmail().equals(email));
		
	}
	
}
