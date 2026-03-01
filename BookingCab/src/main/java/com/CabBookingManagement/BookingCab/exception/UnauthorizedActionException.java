package com.CabBookingManagement.BookingCab.exception;

public class UnauthorizedActionException extends RuntimeException {
	
    public UnauthorizedActionException(String message) {
        super(message);
    }
    
}
