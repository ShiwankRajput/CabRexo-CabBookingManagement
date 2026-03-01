package com.CabBookingManagement.BookingCab.entity;

import com.CabBookingManagement.BookingCab.enumType.VehicleType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Vehicle {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Enumerated(EnumType.STRING)
	private VehicleType type;
	
    @Column(unique = true, nullable = false)
	private String numberPlate;
	
	@ManyToOne
	@JoinColumn(name="owner_id", nullable = false)
	private User owner;
	
	public Vehicle() {
		
	}

	public Vehicle(Long id, VehicleType type, String numberPlate, User owner) {
		super();
		this.id = id;
		this.type = type;
		this.numberPlate = numberPlate;
		this.owner = owner;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public VehicleType getType() {
		return type;
	}

	public void setType(VehicleType type) {
		this.type = type;
	}

	public String getNumberPlate() {
		return numberPlate;
	}

	public void setNumberPLate(String numberPlate) {
		this.numberPlate = numberPlate;
	}

	public User getOwner() {
		return owner;
	}

	public void setOwner(User owner) {
		this.owner = owner;
	}
	
}
