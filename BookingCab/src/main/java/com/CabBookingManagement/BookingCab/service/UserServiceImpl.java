package com.CabBookingManagement.BookingCab.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.CabBookingManagement.BookingCab.dto.UserRequestDTO;
import com.CabBookingManagement.BookingCab.dto.UserResponseDTO;
import com.CabBookingManagement.BookingCab.entity.User;
import com.CabBookingManagement.BookingCab.exception.EmailAlreadyExistsException;
import com.CabBookingManagement.BookingCab.repository.UserRepository;
import com.CabBookingManagement.BookingCab.util.UserMapper;

@Service
public class UserServiceImpl implements UserService{

	private UserRepository userRepository;
	
	private PasswordEncoder passwordEncoder;
	
	public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	@Override
	public UserResponseDTO registerUser(UserRequestDTO requestDTO) {
		
		if(userRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
			throw new EmailAlreadyExistsException(
					"Email already registered : " + requestDTO.getEmail());
		}
		
		User user = UserMapper.toEntity(requestDTO);
		user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
		
		User savedUser = userRepository.save(user);
		return UserMapper.toDTO(savedUser);
		
	}
	
}
