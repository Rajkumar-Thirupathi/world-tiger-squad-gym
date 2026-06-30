package com.worldtigersquad.controller;

import com.worldtigersquad.model.PTBooking;
import com.worldtigersquad.model.Member;
import com.worldtigersquad.model.Trainer;
import com.worldtigersquad.service.PTBookingService;
import com.worldtigersquad.service.MemberService;
import com.worldtigersquad.service.TrainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pt-booking")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PTBookingController {

    private final PTBookingService ptBookingService;
    private final MemberService memberService;
    private final TrainerService trainerService;

    @PostMapping
    public ResponseEntity<?> createPTBooking(@RequestBody PTBooking booking) {
        try {
            // Validate and fetch Member
            if (booking.getMember() == null || booking.getMember().getId() == null) {
                return ResponseEntity.badRequest().body("Member ID is required");
            }

            Long memberId = booking.getMember().getId();
            Member member = memberService.getMemberById(memberId)
                    .orElseThrow(() -> new RuntimeException("Member not found with ID: " + memberId));

            // Validate and fetch Trainer
            if (booking.getTrainer() == null || booking.getTrainer().getId() == null) {
                return ResponseEntity.badRequest().body("Trainer ID is required");
            }

            Long trainerId = booking.getTrainer().getId();
            Trainer trainer = trainerService.getTrainerById(trainerId)
                    .orElseThrow(() -> new RuntimeException("Trainer not found with ID: " + trainerId));

            // Set the fetched objects
            booking.setMember(member);
            booking.setTrainer(trainer);
            booking.setStatus(PTBooking.BookingStatus.PENDING);

            // Save and return
            PTBooking savedBooking = ptBookingService.save(booking);
            return ResponseEntity.ok(savedBooking);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error creating booking: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<PTBooking>> getAllBookings() {
        return ResponseEntity.ok(ptBookingService.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PTBooking> getBookingById(@PathVariable Long id) {
        return ptBookingService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<PTBooking>> getBookingsByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(ptBookingService.getBookingsByMemberId(memberId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBooking(@PathVariable Long id) {
        ptBookingService.deleteBooking(id);
        return ResponseEntity.ok("Booking deleted successfully");
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveBooking(@PathVariable Long id) {
        try {
            Optional<PTBooking> booking = ptBookingService.getById(id);
            if (booking.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            PTBooking ptBooking = booking.get();
            ptBooking.setStatus(PTBooking.BookingStatus.APPROVED);
            PTBooking updated = ptBookingService.save(ptBooking);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error approving booking: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<?> rejectBooking(@PathVariable Long id) {
        try {
            Optional<PTBooking> booking = ptBookingService.getById(id);
            if (booking.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            PTBooking ptBooking = booking.get();
            ptBooking.setStatus(PTBooking.BookingStatus.REJECTED);
            PTBooking updated = ptBookingService.save(ptBooking);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error rejecting booking: " + e.getMessage());
        }
    }
}