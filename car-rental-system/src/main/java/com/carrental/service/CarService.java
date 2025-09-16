package com.carrental.service;

import com.carrental.model.Car;
import com.carrental.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

 
    public Car addCar(Car car) {
        return carRepository.save(car);
    }

   
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(Long id) {
        return carRepository.findById(id).orElse(null);
    }


    public Car updateCar(Long id, Car updatedCar) {
        Car car = getCarById(id);
        if (car != null) {
            car.setVariant(updatedCar.getVariant());
            car.setSeats(updatedCar.getSeats());
            car.setMileage(updatedCar.getMileage());
            car.setFuelType(updatedCar.getFuelType());
            car.setLocation(updatedCar.getLocation());
            car.setChargesPerDay(updatedCar.getChargesPerDay());
            car.setDescription(updatedCar.getDescription());
            car.setAvailability(updatedCar.isAvailability());
            return carRepository.save(car);
        }
        return null;
    }

  
    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }
    public List<Car> getAvailableCarsInLocation(String location) {
        return carRepository.findByLocationAndAvailability(location, true);
    }

}
