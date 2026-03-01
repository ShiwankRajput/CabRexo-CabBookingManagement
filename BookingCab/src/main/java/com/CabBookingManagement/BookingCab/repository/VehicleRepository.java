package com.CabBookingManagement.BookingCab.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CabBookingManagement.BookingCab.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long>{

	 List<Vehicle> findByOwnerEmail(String email);

	 boolean existsByNumberPlate(String numberPlate);
	
}
