package io.github.rabah.usthb.club.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import org.hibernate.validator.constraints.URL;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Candidate {

    @Id
    @Column(nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    @Email
    private String email;

    @URL
    private String githubLink;

    @URL
    private String portfolioLink;

    @URL
    private String linkedInLink;

    @Column(nullable = false)
    private String universityName;

    @Column(nullable = false)
    private String universityCertificate;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CandidateState state;

    @ManyToMany
    @JoinTable(
            name="user_skill",
            joinColumns = @JoinColumn(name = "studentId"),
            inverseJoinColumns = @JoinColumn(name = "skillId")
    )
    private Set<Skill> skills = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name="user_department",
            joinColumns = @JoinColumn(name = "studentId",nullable = false),
            inverseJoinColumns = @JoinColumn(name = "departmentId",nullable = false)
    )
    private Set<Department> departments = new HashSet<>();

    @Column(nullable = false)
    private String heardFrom;

    @Column(nullable = false)
    private String whyJoin;

    private String reasonOutcome;

    @OneToOne(mappedBy = "candidate")
    private CandidateToken token;


}
