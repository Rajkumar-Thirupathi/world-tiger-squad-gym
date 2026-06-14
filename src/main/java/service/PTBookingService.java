package com.worldtigersquad.service;

import com.worldtigersquad.model.PTBooking;
import com.worldtigersquad.repository.PTBookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PTBookingService {

    private final PTBookingRepository ptBookingRepository;

    public PTBooking createBooking(PTBooking booking) {
        booking.setStatus(PTBooking.BookingStatus.PENDING);
        return ptBookingRepository.save(booking);
    }

    public List<PTBooking> getAllBookings() {
        return ptBookingRepository.findAll();
    }

    public Optional<PTBooking> getBookingById(Long id) {
        return ptBookingRepository.findById(id);
    }

    public List<PTBooking> getBookingsByMemberId(Long memberId) {
        return ptBookingRepository.findByMemberId(memberId);
    }

    public List<PTBooking> getBookingsByTrainerId(Long trainerId) {
        return ptBookingRepository.findByTrainerId(trainerId);
    }

    public PTBooking approveBooking(Long id) {
        PTBooking booking = ptBookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(PTBooking.BookingStatus.APPROVED);
        return ptBookingRepository.save(booking);
    }

    public PTBooking rejectBooking(Long id) {
        PTBooking booking = ptBookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(PTBooking.BookingStatus.REJECTED);
        return ptBookingRepository.save(booking);
    }

    public void deleteBooking(Long id) {
        ptBookingRepository.deleteById(id);
    }
}