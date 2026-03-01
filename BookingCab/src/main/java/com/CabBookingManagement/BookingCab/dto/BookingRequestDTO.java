package com.CabBookingManagement.BookingCab.dto;

import jakarta.validation.constraints.NotNull;

public class BookingRequestDTO {

    @NotNull(message = "Ride id required")
	private Long rideId;
	
	public BookingRequestDTO() {
		
	}

	public BookingRequestDTO(@NotNull(message = "Ride id required") Long rideId) {
		super();
		this.rideId = rideId;
	}

	public Long getRideId() {
		return rideId;
	}

	public void setRideId(Long rideId) {
		this.rideId = rideId;
	}
	
}
