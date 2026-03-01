package com.CabBookingManagement.BookingCab.util;

import com.CabBookingManagement.BookingCab.dto.RideResponseDTO;
import com.CabBookingManagement.BookingCab.entity.Ride;

public class RideMapper {

	public static RideResponseDTO toDTO(Ride ride) {
		
		RideResponseDTO dto = new RideResponseDTO();
		
		dto.setId(null);
		dto.setSource(ride.getSource());
        dto.setDestination(ride.getDestination());
        dto.setDepartureTime(ride.getDepartureTime());
        dto.setPrice(ride.getPrice());
        dto.setAvailableSeats(ride.getAvailableSeats());
        dto.setDriverName(ride.getDriver().getName());
        dto.setVehicleType(
                ride.getVehicle().getType().name());

        return dto;
		
	}
	
}
