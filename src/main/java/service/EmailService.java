package com.worldtigersquad.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendPasswordResetEmail(String toEmail, String resetToken) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("World Tiger Squad - Password Reset Request");
        message.setText(
                "Hello,\n\n" +
                        "We received a request to reset your password for World Tiger Squad.\n\n" +
                        "Your password reset code is: " + resetToken + "\n\n" +
                        "Enter this code on the reset password page to set a new password.\n" +
                        "This code is valid for 15 minutes.\n\n" +
                        "If you did not request this, please ignore this email.\n\n" +
                        "World Tiger Squad - Elite Fitness & Training\n" +
                        "2022 WFF World Champion Gym"
        );
        mailSender.send(message);
    }
}