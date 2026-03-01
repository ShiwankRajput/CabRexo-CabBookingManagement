package com.CabBookingManagement.BookingCab.entity;

import com.CabBookingManagement.BookingCab.enumType.BookingStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	private User passenger;
	
	@ManyToOne
	private Ride ride;
	
	@Enumerated(EnumType.STRING)
	private BookingStatus status;

	public Booking() {
		
	}
	
	public Booking(Long id, User passenger, Ride ride, BookingStatus status) {
		super();
		this.id = id;
		this.passenger = passenger;
		this.ride = ride;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getPassenger() {
		return passenger;
	}

	public void setPassenger(User passenger) {
		this.passenger = passenger;
	}

	public Ride getRide() {
		return ride;
	}

	public void setRide(Ride ride) {
		this.ride = ride;
	}

	public BookingStatus getStatus() {
		return status;
	}

	public void setStatus(BookingStatus status) {
		this.status = status;
	}
	
}
