package com.worldtigersquad.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String firstName;
    private String lastName;
    private String phone;
    private String address;
    private LocalDate dateOfBirth;
    private String gender;
    private String profilePhoto;

    @Enumerated(EnumType.STRING)
    private MembershipStatus membershipStatus;

    private LocalDate membershipStartDate;
    private LocalDate membershipEndDate;

    public enum MembershipStatus {
        ACTIVE, INACTIVE, EXPIRED
    }
}