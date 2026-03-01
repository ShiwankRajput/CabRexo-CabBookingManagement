package com.CabBookingManagement.BookingCab.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.CabBookingManagement.BookingCab.dto.RideRequestDTO;
import com.CabBookingManagement.BookingCab.dto.RideResponseDTO;
import com.CabBookingManagement.BookingCab.entity.Ride;
import com.CabBookingManagement.BookingCab.entity.User;
import com.CabBookingManagement.BookingCab.entity.Vehicle;
import com.CabBookingManagement.BookingCab.enumType.VehicleType;
import com.CabBookingManagement.BookingCab.exception.RideNotFoundException;
import com.CabBookingManagement.BookingCab.exception.UnauthorizedActionException;
import com.CabBookingManagement.BookingCab.exception.UserNotFoundException;
import com.CabBookingManagement.BookingCab.exception.VehicleNotFoundException;
import com.CabBookingManagement.BookingCab.repository.RideRepository;
import com.CabBookingManagement.BookingCab.repository.UserRepository;
import com.CabBookingManagement.BookingCab.repository.VehicleRepository;
import com.CabBookingManagement.BookingCab.util.RideMapper;

@Service
public class RideServiceImpl implements RideService{

	private UserRepository userRepository;
	private VehicleRepository vehicleRepository;
	private RideRepository rideRepository;
	
	public RideServiceImpl(UserRepository userRepository, VehicleRepository vehicleRepository,
			RideRepository rideRepository) {
		super();
		this.userRepository = userRepository;
		this.vehicleRepository = vehicleRepository;
		this.rideRepository = rideRepository;
	}

	@Override
	public RideResponseDTO createRide(RideRequestDTO dto, String driverEmail) {
		
		User driver = userRepository.findByEmail(driverEmail)
				.orElseThrow(() -> new UserNotFoundException("Driver not Found"));
		
		Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
		        .orElseThrow(() ->
		                new VehicleNotFoundException("Vehicle not found"));
		
		Ride ride = new Ride();

        ride.setSource(dto.getSource());
        ride.setDestination(dto.getDestination());
        ride.setDepartureTime(dto.getDepartureTime());
        ride.setPrice(dto.getPrice());
        ride.setAvailableSeats(dto.getAvailableSeats());
        ride.setDriver(driver);
        ride.setVehicle(vehicle);

        Ride savedRide = rideRepository.save(ride);

        return RideMapper.toDTO(savedRide);
		
	}

	@Override
	public List<RideResponseDTO> searchRides(
	        String source,
	        String destination,
	        String vehicleType,
	        LocalDate date,
	        Double minPrice,
	        Double maxPrice) {

	    VehicleType type = null;

	    if (vehicleType != null) {
	        type = VehicleType.valueOf(vehicleType);
	    }

	    List<Ride> rides = rideRepository.searchRides(
	            source,
	            destination,
	            type,
	            date,
	            minPrice,
	            maxPrice
	    );

	    return rides.stream()
	            .map(RideMapper::toDTO)
	            .toList();
	}
	
	@Override
	public List<RideResponseDTO> getAllRides() {

	    return rideRepository.findAll()
	            .stream()
	            .map(RideMapper::toDTO)
	            .toList();
	}
	
	@Override
	public RideResponseDTO updateRide(
	        Long rideId,
	        RideRequestDTO dto,
	        String driverEmail) {

		Ride ride = rideRepository.findById(rideId)
		        .orElseThrow(() ->
		                new RideNotFoundException("Ride not found"));

		if (!ride.getDriver().getEmail().equals(driverEmail)) {
		    throw new UnauthorizedActionException("Not your ride");
		}

	    ride.setSource(dto.getSource());
	    ride.setDestination(dto.getDestination());
	    ride.setDepartureTime(dto.getDepartureTime());
	    ride.setPrice(dto.getPrice());
	    ride.setAvailableSeats(dto.getAvailableSeats());

	    Ride savedRide = rideRepository.save(ride);

	    return RideMapper.toDTO(savedRide);
	}
	
}
