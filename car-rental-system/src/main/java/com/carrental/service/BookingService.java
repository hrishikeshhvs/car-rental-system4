package com.carrental.service;

import com.carrental.model.Booking;
import com.carrental.model.Status;
import com.carrental.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking createBooking(Booking booking) {
    
        boolean isCarAlreadyBooked = bookingRepository.existsByCarAndStatus(booking.getCar(), Status.APPROVED);

        if (isCarAlreadyBooked) {
            throw new RuntimeException("Car is already booked by another user.");
        }

        booking.setStatus(Status.PENDING); 
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public void cancelBooking(Long id) {
        bookingRepository.deleteById(id);
    }
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }


	
}



