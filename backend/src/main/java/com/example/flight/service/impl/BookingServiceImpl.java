package com.example.flight.service.impl;

import com.example.flight.model.Booking;
import com.example.flight.repository.BookingRepository;
import com.example.flight.service.BookingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<Booking> findAll() { return bookingRepository.findAll(); }

    @Override
    public Optional<Booking> findById(Long id) { return bookingRepository.findById(id); }

    @Override
    public List<Booking> findByUserId(Long userId) { return bookingRepository.findByUserId(userId); }

    @Override
    public List<Booking> findByFlightId(Long flightId) { return bookingRepository.findByFlightId(flightId); }

    @Override
    public Booking save(Booking booking) { return bookingRepository.save(booking); }

    @Override
    public void deleteById(Long id) { bookingRepository.deleteById(id); }
}
