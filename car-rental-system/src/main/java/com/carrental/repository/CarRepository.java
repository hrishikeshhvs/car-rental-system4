package com.carrental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.carrental.model.Car;
import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByLocationAndAvailability(String location, boolean availability);
}
