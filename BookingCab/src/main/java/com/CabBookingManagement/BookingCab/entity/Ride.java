package com.CabBookingManagement.BookingCab.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Ride {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String source;
	
	private String destination;
	
	private LocalDateTime departureTime;
	
	private Double price;
	
	private Integer availableSeats;
	
	@ManyToOne
	private Vehicle vehicle;
	
	@ManyToOne
	private User driver;
	
	public Ride() {
		
	}

	public Ride(Long id, String source, String destination, LocalDateTime departureTime, Double price,
			Integer availableSeats, Vehicle vehicle, User driver) {
		super();
		this.id = id;
		source = source;
		this.destination = destination;
		this.departureTime = departureTime;
		this.price = price;
		this.availableSeats = availableSeats;
		this.vehicle = vehicle;
		this.driver = driver;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getAvailableSeats() {
		return availableSeats;
	}

	public void setAvailableSeats(Integer availableSeats) {
		this.availableSeats = availableSeats;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public User getDriver() {
		return driver;
	}

	public void setDriver(User driver) {
		this.driver = driver;
	}
	
}
