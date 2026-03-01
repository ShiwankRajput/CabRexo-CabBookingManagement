package com.CabBookingManagement.BookingCab.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CabBookingManagement.BookingCab.dto.VehicleRequestDTO;
import com.CabBookingManagement.BookingCab.dto.VehicleResponseDTO;
import com.CabBookingManagement.BookingCab.entity.User;
import com.CabBookingManagement.BookingCab.entity.Vehicle;
import com.CabBookingManagement.BookingCab.enumType.VehicleType;
import com.CabBookingManagement.BookingCab.exception.UnauthorizedActionException;
import com.CabBookingManagement.BookingCab.exception.UserNotFoundException;
import com.CabBookingManagement.BookingCab.exception.VehicleAlreadyExistsException;
import com.CabBookingManagement.BookingCab.exception.VehicleNotFoundException;
import com.CabBookingManagement.BookingCab.repository.UserRepository;
import com.CabBookingManagement.BookingCab.repository.VehicleRepository;
import com.CabBookingManagement.BookingCab.util.VehicleMapper;

@Service
public class VehicleServiceImpl implements VehicleService{

	
	@Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private UserRepository userRepository;
	
	@Override
	public VehicleResponseDTO addVehicle(VehicleRequestDTO dto, String driverEmail) {
		
		if(vehicleRepository.existsByNumberPlate(dto.getNumberPlate())) {
		    throw new VehicleAlreadyExistsException(
		            "Vehicle already registered");
		}

		User driver = userRepository.findByEmail(driverEmail)
		        .orElseThrow(() ->
		                new UserNotFoundException("Driver not found"));

	    Vehicle vehicle = new Vehicle();

	    vehicle.setType(VehicleType.valueOf(dto.getType()));
	    vehicle.setNumberPLate(dto.getNumberPlate());
	    vehicle.setOwner(driver);

	    return VehicleMapper.toDTO(
	            vehicleRepository.save(vehicle));
		
	}

	@Override
	public List<VehicleResponseDTO> getMyVehicles(String driverEmail) {
		
		return vehicleRepository.findByOwnerEmail(driverEmail)
	            .stream()
	            .map(VehicleMapper::toDTO)
	            .toList();
		
	}

	@Override
	public void deleteVehicle(Long vehicleId, String driverEmail) {
		
		Vehicle vehicle = vehicleRepository.findById(vehicleId)
		        .orElseThrow(() ->
		                new VehicleNotFoundException("Vehicle not found"));

		if(!vehicle.getOwner().getEmail().equals(driverEmail)) {
		    throw new UnauthorizedActionException("Not your vehicle");
		}

	    vehicleRepository.delete(vehicle);
		
	}
	
}