package com.worldtigersquad.controller;

import com.worldtigersquad.model.PTBooking;
import com.worldtigersquad.service.PTBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PTBookingController {

    private final PTBookingService ptBookingService;

    @PostMapping
    public ResponseEntity<PTBooking> createBooking(@RequestBody PTBooking booking) {
        return ResponseEntity.ok(ptBookingService.createBooking(booking));
    }

    @GetMapping
    public ResponseEntity<List<PTBooking>> getAllBookings() {
        return ResponseEntity.ok(ptBookingService.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PTBooking> getBookingById(@PathVariable Long id) {
        return ptBookingService.getBookingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<PTBooking>> getBookingsByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(ptBookingService.getBookingsByMemberId(memberId));
    }

    @GetMapping("/trainer/{trainerId}")
    public ResponseEntity<List<PTBooking>> getBookingsByTrainer(@PathVariable Long trainerId) {
        return ResponseEntity.ok(ptBookingService.getBookingsByTrainerId(trainerId));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<PTBooking> approveBooking(@PathVariable Long id) {
        return ResponseEntity.ok(ptBookingService.approveBooking(id));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<PTBooking> rejectBooking(@PathVariable Long id) {
        return ResponseEntity.ok(ptBookingService.rejectBooking(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBooking(@PathVariable Long id) {
        ptBookingService.deleteBooking(id);
        return ResponseEntity.ok("Booking deleted successfully");
    }
}