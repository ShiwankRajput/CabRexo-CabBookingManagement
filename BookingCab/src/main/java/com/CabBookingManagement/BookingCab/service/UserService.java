package com.CabBookingManagement.BookingCab.service;

import com.CabBookingManagement.BookingCab.dto.UserRequestDTO;
import com.CabBookingManagement.BookingCab.dto.UserResponseDTO;

public interface UserService {

	UserResponseDTO registerUser(UserRequestDTO requestDTO);
	
}
