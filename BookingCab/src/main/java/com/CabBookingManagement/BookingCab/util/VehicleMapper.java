package com.CabBookingManagement.BookingCab.util;

import com.CabBookingManagement.BookingCab.dto.VehicleResponseDTO;
import com.CabBookingManagement.BookingCab.entity.Vehicle;

public class VehicleMapper {

    public static VehicleResponseDTO toDTO(Vehicle vehicle) {

        VehicleResponseDTO dto = new VehicleResponseDTO();

        dto.setId(vehicle.getId());
        dto.setType(vehicle.getType().name());
        dto.setNumberPlate(vehicle.getNumberPlate());
        dto.setOwnerName(vehicle.getOwner().getName());

        return dto;
    }
}