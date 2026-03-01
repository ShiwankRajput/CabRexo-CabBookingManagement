package com.CabBookingManagement.BookingCab.service;

import java.util.List;

import com.CabBookingManagement.BookingCab.dto.VehicleRequestDTO;
import com.CabBookingManagement.BookingCab.dto.VehicleResponseDTO;

public interface VehicleService {

	VehicleResponseDTO addVehicle(
            VehicleRequestDTO dto,
            String driverEmail);

    List<VehicleResponseDTO> getMyVehicles(String driverEmail);

    void deleteVehicle(Long vehicleId, String driverEmail);
	
}
