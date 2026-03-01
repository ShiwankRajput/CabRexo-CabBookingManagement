package com.CabBookingManagement.BookingCab.dto;

import java.time.LocalDateTime;

public class RideResponseDTO {

	private Long id;
	
	private String source;
	
	private String destination;
	
	private LocalDateTime departureTime;
	
	private Double price;
	
	private Integer availableSeats;
	
	private String vehicleType;
	
	private String driverName;
	
	public RideResponseDTO() {
		
	}

	public RideResponseDTO(Long id, String source, String destination, LocalDateTime departureTime, Double price,
			Integer availableSeats, String vehicleType, String driverName) {
		super();
		this.id = id;
		this.source = source;
		this.destination = destination;
		this.departureTime = departureTime;
		this.price = price;
		this.availableSeats = availableSeats;
		this.vehicleType = vehicleType;
		this.driverName = driverName;
	}

	public Long getId() {
		return id;
	}

	public String getSource() {
		return source;
	}

	public String getDestination() {
		return destination;
	}

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public Double getPrice() {
		return price;
	}

	public Integer getAvailableSeats() {
		return availableSeats;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public String getDriverName() {
		return driverName;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public void setAvailableSeats(Integer availableSeats) {
		this.availableSeats = availableSeats;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	
	
}
