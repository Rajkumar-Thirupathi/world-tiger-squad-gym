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

    public PTBooking save(PTBooking booking) {
        return ptBookingRepository.save(booking);
    }

    public Optional<PTBooking> getById(Long id) {
        return ptBookingRepository.findById(id);
    }

    public List<PTBooking> getAllBookings() {
        return ptBookingRepository.findAll();
    }

    public List<PTBooking> getBookingsByMemberId(Long memberId) {
        return ptBookingRepository.findByMemberId(memberId);
    }

    public List<PTBooking> getBookingsByStatus(PTBooking.BookingStatus status) {
        return ptBookingRepository.findByStatus(status);
    }

    public void deleteBooking(Long id) {
        ptBookingRepository.deleteById(id);
    }
}