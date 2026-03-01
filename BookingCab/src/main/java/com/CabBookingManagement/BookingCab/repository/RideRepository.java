package com.CabBookingManagement.BookingCab.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.CabBookingManagement.BookingCab.entity.Ride;
import com.CabBookingManagement.BookingCab.enumType.VehicleType;

public interface RideRepository extends JpaRepository<Ride, Long>{

	@Query("""
		       SELECT r FROM Ride r
		       WHERE (:source IS NULL OR LOWER(r.source) LIKE LOWER(CONCAT('%', :source, '%')))
		       AND (:destination IS NULL OR LOWER(r.destination) LIKE LOWER(CONCAT('%', :destination, '%')))
		       AND (:vehicleType IS NULL OR r.vehicle.type = :vehicleType)
		       AND (:date IS NULL OR FUNCTION('DATE', r.departureTime) = :date)
		       AND (:minPrice IS NULL OR r.price >= :minPrice)
		       AND (:maxPrice IS NULL OR r.price <= :maxPrice)
		       """)
	List<Ride> searchRides(
		       @Param("source") String source,
		       @Param("destination") String destination,
		       @Param("vehicleType") VehicleType vehicleType,
		       @Param("date") LocalDate date,
		       @Param("minPrice") Double minPrice,
		       @Param("maxPrice") Double maxPrice
	);
	
}
