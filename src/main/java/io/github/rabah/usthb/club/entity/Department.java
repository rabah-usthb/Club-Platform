package io.github.rabah.usthb.club.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int departmentId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DepartmentName departmentName;

    @ManyToMany(mappedBy = "departments")
    private List<Candidate> candidates;
}
