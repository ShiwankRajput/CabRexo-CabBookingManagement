package com.CabBookingManagement.BookingCab.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CabBookingManagement.BookingCab.config.CustomUserDetails;
import com.CabBookingManagement.BookingCab.dto.JwtResponseDTO;
import com.CabBookingManagement.BookingCab.dto.LoginRequestDTO;
import com.CabBookingManagement.BookingCab.security.jwt.JwtUtil;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private AuthenticationManager authenticationManager;
	
	private JwtUtil jwtUtil;
	
	public AuthController(AuthenticationManager authenticationManager, 
			JwtUtil jwtUtil) {
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}
	
	@PostMapping("/authenticate")
	public ResponseEntity<JwtResponseDTO> authenticate(@RequestBody LoginRequestDTO request){
		
		Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
								request.getEmail(),
								request.getPassword()
							)
				);
		
		CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
		
		String token = jwtUtil.generateToken(user.getUsername(), 
					user.getAuthorities().iterator().next().getAuthority()
				);
		
		return ResponseEntity.ok(new JwtResponseDTO(token));
		
	}
	
}
