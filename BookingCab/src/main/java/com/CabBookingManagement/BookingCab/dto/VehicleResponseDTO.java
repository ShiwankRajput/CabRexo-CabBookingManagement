package com.CabBookingManagement.BookingCab.dto;

public class VehicleResponseDTO {

	private Long id;
    private String type;
    private String numberPlate;
    private String ownerName;
    
    public VehicleResponseDTO() {
    	
    }
    
	public VehicleResponseDTO(Long id, String type, String numberPlate, String ownerName) {
		super();
		this.id = id;
		this.type = type;
		this.numberPlate = numberPlate;
		this.ownerName = ownerName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getNumberPlate() {
		return numberPlate;
	}

	public void setNumberPlate(String numberPlate) {
		this.numberPlate = numberPlate;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	
}
