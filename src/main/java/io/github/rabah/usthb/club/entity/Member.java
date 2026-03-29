package io.github.rabah.usthb.club.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import org.hibernate.validator.constraints.URL;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Member {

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

    @ManyToMany
    @JoinTable(
            name="user_skill",
            joinColumns = @JoinColumn(name = "studentId"),
            inverseJoinColumns = @JoinColumn(name = "skillId")
    )
    private Set<Skill> skills = new HashSet<>();

    @ManyToMany
    @Column(nullable = false)
    @JoinTable(
            name="user_department",
            joinColumns = @JoinColumn(name = "studentId"),
            inverseJoinColumns = @JoinColumn(name = "departmentId")
    )
    private Set<Department> departments = new HashSet<>();

    @OneToMany(mappedBy = "member")
    private Set<MemberToken> tokens;

    @Column(nullable = false)
    private String salting;

    @Column(nullable = false)
    private String hashedPassword;

}
