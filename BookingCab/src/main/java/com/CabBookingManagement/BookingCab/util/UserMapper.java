package com.CabBookingManagement.BookingCab.util;

import com.CabBookingManagement.BookingCab.dto.UserRequestDTO;
import com.CabBookingManagement.BookingCab.dto.UserResponseDTO;
import com.CabBookingManagement.BookingCab.entity.User;
import com.CabBookingManagement.BookingCab.enumType.Role;

public class UserMapper {

	public static User toEntity(UserRequestDTO dto) {
		
		User user = new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setRole(Role.valueOf(dto.getRole()));
		
		return user;
	}
	
	public static UserResponseDTO toDTO(User user) {
		UserResponseDTO dto = new UserResponseDTO();
		dto.setId(user.getId());
		dto.setName(user.getName());
		dto.setEmail(user.getEmail());
		dto.setRole(user.getRole().name());
		dto.setRating(user.getRating());
		
		return dto;
	}
	
}
