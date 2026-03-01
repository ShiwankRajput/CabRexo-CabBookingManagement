package com.CabBookingManagement.BookingCab.util;

import com.CabBookingManagement.BookingCab.dto.BookingResponseDTO;
import com.CabBookingManagement.BookingCab.entity.Booking;

public class BookingMapper {

	public static BookingResponseDTO toDTO(Booking booking) {

        BookingResponseDTO dto = new BookingResponseDTO();

        dto.setBookingId(booking.getId());
        dto.setPassengerName(
                booking.getPassenger().getName());
        dto.setRideSource(
                booking.getRide().getSource());
        dto.setRideDestination(
                booking.getRide().getDestination());
        dto.setStatus(
                booking.getStatus().name());

        return dto;
    }
	
}
