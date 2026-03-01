package com.CabBookingManagement.BookingCab.config;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.CabBookingManagement.BookingCab.entity.User;
import com.CabBookingManagement.BookingCab.exception.UserNotFoundException;
import com.CabBookingManagement.BookingCab.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	private UserRepository userRepository;
	
	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		User user = userRepository.findByEmail(email).orElseThrow(
					() -> new UserNotFoundException("User not found")
				);
		
		return new CustomUserDetails(user);
	}

}
