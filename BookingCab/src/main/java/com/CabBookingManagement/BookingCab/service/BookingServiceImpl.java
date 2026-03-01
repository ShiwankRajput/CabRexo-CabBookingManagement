package com.CabBookingManagement.BookingCab.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CabBookingManagement.BookingCab.dto.BookingResponseDTO;
import com.CabBookingManagement.BookingCab.entity.Booking;
import com.CabBookingManagement.BookingCab.entity.Ride;
import com.CabBookingManagement.BookingCab.entity.User;
import com.CabBookingManagement.BookingCab.enumType.BookingStatus;
import com.CabBookingManagement.BookingCab.exception.BookingNotFoundException;
import com.CabBookingManagement.BookingCab.exception.NoSeatsAvailableException;
import com.CabBookingManagement.BookingCab.exception.RideNotFoundException;
import com.CabBookingManagement.BookingCab.exception.UnauthorizedActionException;
import com.CabBookingManagement.BookingCab.exception.UserNotFoundException;
import com.CabBookingManagement.BookingCab.repository.BookingRepository;
import com.CabBookingManagement.BookingCab.repository.RideRepository;
import com.CabBookingManagement.BookingCab.repository.UserRepository;
import com.CabBookingManagement.BookingCab.util.BookingMapper;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;

    // USER requests booking
    @Override
    public BookingResponseDTO requestBooking(
            Long rideId,
            String passengerEmail) {

	    	Ride ride = rideRepository.findById(rideId)
	    	        .orElseThrow(() ->
	    	                new RideNotFoundException("Ride not found with id " + rideId));
	
	    	if (ride.getAvailableSeats() <= 0) {
	    	    throw new NoSeatsAvailableException("No seats available");
	    	}
	
	    	User passenger = userRepository.findByEmail(passengerEmail)
	    	        .orElseThrow(() ->
	    	                new UserNotFoundException("User not found"));

        Booking booking = new Booking();
        booking.setRide(ride);
        booking.setPassenger(passenger);
        booking.setStatus(BookingStatus.PENDING);

        return BookingMapper.toDTO(
                bookingRepository.save(booking));
    }
    
    @Override
    public BookingResponseDTO approveBooking(
            Long bookingId,
            String driverEmail) {

	    	Booking booking = bookingRepository.findById(bookingId)
	    	        .orElseThrow(() ->
	    	                new BookingNotFoundException("Booking not found"));
	
	    	Ride ride = booking.getRide();
	
	    	if (!ride.getDriver().getEmail().equals(driverEmail)) {
	    	    throw new UnauthorizedActionException("Not your ride");
	    	}
	
	    	if (ride.getAvailableSeats() <= 0) {
	    	    throw new NoSeatsAvailableException("No seats left");
	    	}

        booking.setStatus(BookingStatus.APPROVED);

        ride.setAvailableSeats(
                ride.getAvailableSeats() - 1);

        rideRepository.save(ride);

        return BookingMapper.toDTO(
                bookingRepository.save(booking));
    }
    
    @Override
    public BookingResponseDTO rejectBooking(
            Long bookingId,
            String driverEmail) {

	    	Booking booking = bookingRepository.findById(bookingId)
	    	        .orElseThrow(() ->
	    	                new BookingNotFoundException("Booking not found"));
	
	    	if (!booking.getRide().getDriver().getEmail().equals(driverEmail)) {
	    	    throw new UnauthorizedActionException("Not your ride");
	    	}

        booking.setStatus(BookingStatus.REJECTED);

        return BookingMapper.toDTO(
                bookingRepository.save(booking));
    }
    
}
