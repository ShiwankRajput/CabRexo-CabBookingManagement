package com.CabBookingManagement.BookingCab.exception;

import java.net.http.HttpHeaders;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiError> handleUserNotFound(
	        UserNotFoundException ex,
	        HttpServletRequest request) {

	    return buildError(ex, "User Not Found", HttpStatus.NOT_FOUND.value(), request);
	}

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ApiError> handleEmailExists(
	        EmailAlreadyExistsException ex,
	        HttpServletRequest request) {

	    return buildError(
	            ex, "Email Already Exists", HttpStatus.BAD_REQUEST.value(),request);
	    
	}
	
	@ExceptionHandler(RideNotFoundException.class)
	public ResponseEntity<ApiError> handleRideNotFound(
	        RideNotFoundException ex,
	        HttpServletRequest request) {

	    return buildError(ex,"Ride Not Found",HttpStatus.NOT_FOUND.value(),request);
	    
	}
	
	@ExceptionHandler(NoSeatsAvailableException.class)
	public ResponseEntity<ApiError> handleNoSeats(NoSeatsAvailableException ex,
	                                              HttpServletRequest req) 
	{
	    return buildError(ex, "No Seats Available", 400, req);
	    
	}
	
	@ExceptionHandler(UnauthorizedActionException.class)
	public ResponseEntity<ApiError> handleUnauthorized(UnauthorizedActionException ex,
	                                                   HttpServletRequest req) {
		
	    return buildError(ex, "Unauthorized Action", 403, req);
	    
	}
	
	@ExceptionHandler(VehicleAlreadyExistsException.class)
	public ResponseEntity<ApiError> handleVehicleExists(
	        VehicleAlreadyExistsException ex,
	        HttpServletRequest req) {
		
	    return buildError(ex, "Vehicle Exists", 400, req);
	    
	}
	
	private ResponseEntity<ApiError> buildError(
	        RuntimeException ex,
	        String errorTitle,
	        int status,
	        HttpServletRequest request) {

	    ApiError error = new ApiError(
	            LocalDateTime.now(),
	            status,
	            errorTitle,
	            ex.getMessage(),
	            request.getRequestURI());

	    return ResponseEntity.status(status).body(error);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex,
			HttpServletRequest request) {
		
		String message = ex.getBindingResult()
	            .getFieldErrors()
	            .stream()
	            .map(err -> err.getField() + ": " + err.getDefaultMessage())
	            .collect(Collectors.joining(", "));
		
		ApiError error = new ApiError(
				LocalDateTime.now(),
				HttpStatus.BAD_REQUEST.value(),
				"Validation Error",
				message,
				request.getRequestURI());
		
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
		
	}
	
}
