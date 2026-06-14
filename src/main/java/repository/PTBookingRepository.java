package com.worldtigersquad.repository;

import com.worldtigersquad.model.PTBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PTBookingRepository extends JpaRepository<PTBooking, Long> {
    List<PTBooking> findByMemberId(Long memberId);
    List<PTBooking> findByTrainerId(Long trainerId);
    List<PTBooking> findByStatus(PTBooking.BookingStatus status);
}