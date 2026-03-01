package com.CabBookingManagement.BookingCab.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.CabBookingManagement.BookingCab.dto.RideRequestDTO;
import com.CabBookingManagement.BookingCab.dto.RideResponseDTO;
import com.CabBookingManagement.BookingCab.service.RideService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/rides")
public class RideController {
	
	private RideService rideService;
	
	public RideController(RideService rideService) {
		super();
		this.rideService = rideService;
	}
	
	@PostMapping
	@PreAuthorize("hasRole('DRIVER')")
	public ResponseEntity<RideResponseDTO> createRides(
				@Valid @RequestBody RideRequestDTO dto,
				Authentication authentication
			) {
		
		String email = authentication.getName();
		
		RideResponseDTO response = rideService.createRide(dto, email);
		
		return ResponseEntity.ok(response);
		
	}
	
	@GetMapping("/search")
	@PreAuthorize("hasAnyRole('USER','DRIVER')")
	public ResponseEntity<List<RideResponseDTO>> searchRides(

	        @RequestParam(required = false) String source,
	        @RequestParam(required = false) String destination,
	        @RequestParam(required = false) String vehicleType,
	        @RequestParam(required = false) LocalDate date,
	        @RequestParam(required = false) Double minPrice,
	        @RequestParam(required = false) Double maxPrice
	) {

	    List<RideResponseDTO> rides =
	            rideService.searchRides(
	                    source,
	                    destination,
	                    vehicleType,
	                    date,
	                    minPrice,
	                    maxPrice
	            );

	    return ResponseEntity.ok(rides);
	}
	
	@GetMapping
	@PreAuthorize("hasAnyRole('USER','DRIVER')")
	public ResponseEntity<List<RideResponseDTO>> viewRides() {

	    List<RideResponseDTO> rides = rideService.getAllRides();

	    return ResponseEntity.ok(rides);
	}
	
	//Only ride owner can update ride.
	@PutMapping("/{rideId}")
	@PreAuthorize("@rideSecurity.isOwner(#rideId, authentication.name)")
	public ResponseEntity<RideResponseDTO> updateRide(
	        @PathVariable Long rideId,
	        @Valid @RequestBody RideRequestDTO dto,
	        Authentication authentication) {

	    RideResponseDTO updatedRide =
	            rideService.updateRide(
	                    rideId,
	                    dto,
	                    authentication.getName());

	    return ResponseEntity.ok(updatedRide);
	}

}
