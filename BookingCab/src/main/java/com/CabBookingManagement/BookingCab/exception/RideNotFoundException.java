package com.CabBookingManagement.BookingCab.exception;

public class RideNotFoundException extends RuntimeException {
	
    public RideNotFoundException(String message) {
        super(message);
    }
    
}
