package com.CabBookingManagement.BookingCab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CabBookingManagement.BookingCab.dto.VehicleRequestDTO;
import com.CabBookingManagement.BookingCab.dto.VehicleResponseDTO;
import com.CabBookingManagement.BookingCab.service.VehicleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

	@Autowired
    private VehicleService vehicleService;
	
	@PostMapping
	@PreAuthorize("hasRole('DRIVER')")
	public ResponseEntity<VehicleResponseDTO> addVehicle(
	        @Valid @RequestBody VehicleRequestDTO dto,
	        Authentication auth) {

	    return ResponseEntity.ok(
	            vehicleService.addVehicle(dto, auth.getName()));
	}
	
	@GetMapping("/my")
	@PreAuthorize("hasRole('DRIVER')")
	public ResponseEntity<List<VehicleResponseDTO>> myVehicles(
	        Authentication auth) {

	    return ResponseEntity.ok(
	            vehicleService.getMyVehicles(auth.getName()));
	}
	
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('DRIVER')")
	public ResponseEntity<String> deleteVehicle(
	        @PathVariable Long id,
	        Authentication auth) {

	    vehicleService.deleteVehicle(id, auth.getName());

	    return ResponseEntity.ok("Vehicle deleted");
	}
	
}
