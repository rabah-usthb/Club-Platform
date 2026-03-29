package io.github.rabah.usthb.club.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Skill {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int skillId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SkillName skillName;

    @ManyToMany(mappedBy = "skills")
    private List<Candidate> candidates;
}
