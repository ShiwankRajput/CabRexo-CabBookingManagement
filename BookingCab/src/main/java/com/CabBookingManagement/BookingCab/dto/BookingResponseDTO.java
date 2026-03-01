package com.CabBookingManagement.BookingCab.dto;

public class BookingResponseDTO {

	private Long bookingId;
    private String passengerName;
    private String rideSource;
    private String rideDestination;
    private String status;
    
    public BookingResponseDTO() {
    	
    }
    
	public BookingResponseDTO(Long bookingId, String passengerName, String rideSource, String rideDestination,
			String status) {
		super();
		this.bookingId = bookingId;
		this.passengerName = passengerName;
		this.rideSource = rideSource;
		this.rideDestination = rideDestination;
		this.status = status;
	}

	public Long getBookingId() {
		return bookingId;
	}

	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public String getRideSource() {
		return rideSource;
	}

	public void setRideSource(String rideSource) {
		this.rideSource = rideSource;
	}

	public String getRideDestination() {
		return rideDestination;
	}

	public void setRideDestination(String rideDestination) {
		this.rideDestination = rideDestination;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
}
