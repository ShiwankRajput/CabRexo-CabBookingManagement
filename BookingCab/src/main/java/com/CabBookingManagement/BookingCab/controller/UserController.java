package com.CabBookingManagement.BookingCab.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CabBookingManagement.BookingCab.dto.UserRequestDTO;
import com.CabBookingManagement.BookingCab.dto.UserResponseDTO;
import com.CabBookingManagement.BookingCab.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody UserRequestDTO requestDTO) {
		
		UserResponseDTO responseDTO = userService.registerUser(requestDTO);
		
		return ResponseEntity.ok(responseDTO);
		
	}
	
}
