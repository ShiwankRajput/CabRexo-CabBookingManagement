package com.CabBookingManagement.BookingCab.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class VehicleRequestDTO {

	@NotBlank(message = "Vehicle type required")
    private String type;

    @NotBlank(message = "Number plate required")
    @Size(min = 6, max = 12)
    private String numberPlate;
	
	public VehicleRequestDTO() {
		
	}

	public VehicleRequestDTO(@NotBlank(message = "Vehicle type required") String type,
			@NotBlank(message = "Number plate required") @Size(min = 6, max = 12) String numberPlate) {
		super();
		this.type = type;
		this.numberPlate = numberPlate;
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
	
}
