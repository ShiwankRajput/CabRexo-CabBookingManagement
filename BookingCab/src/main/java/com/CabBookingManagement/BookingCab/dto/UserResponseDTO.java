package com.CabBookingManagement.BookingCab.dto;

public class UserResponseDTO {

	private Long id;
	
	private String name;
	
	private String email;
	
	private Double rating;
	
	private String role;
	
	public UserResponseDTO() {
		
	}

	public UserResponseDTO(Long id, String name, String email, Double rating, String role) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.rating = rating;
		this.role = role;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
}
