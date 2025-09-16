package com.carrental.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.carrental.model.Booking;
import com.carrental.model.Car;
import com.carrental.model.Status;



@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByCarAndStatus(Car car, Status status);
    List<Booking> findByUserId(Long userId);
    
}
