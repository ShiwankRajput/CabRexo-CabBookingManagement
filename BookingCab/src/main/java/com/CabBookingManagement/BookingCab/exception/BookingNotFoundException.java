package com.CabBookingManagement.BookingCab.exception;

public class BookingNotFoundException extends RuntimeException {
	
    public BookingNotFoundException(String message){
        super(message);
    }
    
}
