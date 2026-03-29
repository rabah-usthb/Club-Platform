package io.github.rabah.usthb.club.entity;

import jakarta.persistence.*;

@Entity
public class CandidateToken {
    @Id
    private String tokenValue;

    @OneToOne
    @JoinColumn(name = "studentId",nullable = false)
    private Candidate candidate;
}
