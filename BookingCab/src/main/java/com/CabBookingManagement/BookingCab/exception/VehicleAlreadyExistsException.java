package com.CabBookingManagement.BookingCab.exception;

public class VehicleAlreadyExistsException extends RuntimeException {
	
    public VehicleAlreadyExistsException(String msg) {
        super(msg);
    }
    
}