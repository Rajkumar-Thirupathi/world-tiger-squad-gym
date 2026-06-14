package com.worldtigersquad.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "membership_plans")
public class MembershipPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private String description;
    private Double price;
    private Integer durationMonths;

    @Enumerated(EnumType.STRING)
    private PlanType planType;

    private boolean active = true;

    public enum PlanType {
        MONTHLY, QUARTERLY, ANNUAL
    }
}