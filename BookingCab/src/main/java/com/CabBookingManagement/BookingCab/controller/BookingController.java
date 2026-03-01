package com.CabBookingManagement.BookingCab.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CabBookingManagement.BookingCab.dto.BookingRequestDTO;
import com.CabBookingManagement.BookingCab.dto.BookingResponseDTO;
import com.CabBookingManagement.BookingCab.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;
    
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<BookingResponseDTO> requestBooking(
            @Valid @RequestBody BookingRequestDTO dto,
            Authentication auth) {

        return ResponseEntity.ok(
                bookingService.requestBooking(
                        dto.getRideId(),
                        auth.getName()));
    }
    
    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<BookingResponseDTO> approve(
            @PathVariable Long id,
            Authentication auth) {

        return ResponseEntity.ok(
                bookingService.approveBooking(id, auth.getName()));
    }
    
    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<BookingResponseDTO> reject(
            @PathVariable Long id,
            Authentication auth) {

        return ResponseEntity.ok(
                bookingService.rejectBooking(id, auth.getName()));
    }
   
}
