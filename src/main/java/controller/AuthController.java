package com.worldtigersquad.controller;

import com.worldtigersquad.model.User;
import com.worldtigersquad.model.Member;
import com.worldtigersquad.model.LoginRequest;
import com.worldtigersquad.service.EmailService;
import com.worldtigersquad.service.UserService;
import com.worldtigersquad.service.MemberService;
import com.worldtigersquad.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.Random;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;
    private final MemberService memberService;
    private final EmailService emailService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        Optional<User> userOpt = userService.getUserByUsername(username);

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body("Invalid username or password!");
        }

        User user = userOpt.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid username or password!");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("username", user.getUsername());
        response.put("role", user.getRole().name());
        response.put("email", user.getEmail());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.existsByUsername(user.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists!");
        }
        if (userService.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists!");
        }

        User savedUser = userService.createUser(user);

        // If MEMBER role, create member record automatically
        if (user.getRole() == User.Role.MEMBER) {
            try {
                Member member = new Member();
                member.setUser(savedUser);
                member.setFirstName(user.getUsername());
                member.setLastName("User");
                member.setMembershipStatus(Member.MembershipStatus.ACTIVE);
                member.setMembershipStartDate(LocalDate.now());
                memberService.createMember(member);
            } catch (Exception e) {
                System.out.println("Warning: Could not create member profile: " + e.getMessage());
            }
        }

        savedUser.setPassword(null);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/test")
    public ResponseEntity<?> test() {
        return ResponseEntity.ok("World Tiger Squad API is running!");
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(404).body("No account found with this email!");
        }
        User user = userOpt.get();
        String resetToken = String.valueOf(new Random().nextInt(900000) + 100000);
        user.setResetToken(resetToken);
        user.setResetTokenExpiry(LocalDateTime.now().plusMinutes(15));
        userRepository.save(user);
        try {
            emailService.sendPasswordResetEmail(email, resetToken);
            return ResponseEntity.ok("Password reset code sent to your email!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to send email. Please try again.");
        }
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String code = request.get("code");
        String newPassword = request.get("newPassword");
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Account not found!");
        }
        User user = userOpt.get();
        if (user.getResetToken() == null || !user.getResetToken().equals(code)) {
            return ResponseEntity.status(400).body("Invalid reset code!");
        }
        if (user.getResetTokenExpiry() == null || user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
            return ResponseEntity.status(400).body("Reset code has expired! Please request a new one.");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null);
        user.setResetTokenExpiry(null);
        userRepository.save(user);
        return ResponseEntity.ok("Password reset successfully! You can now login.");
    }
}