package io.github.rabah.usthb.club.entity;

import jakarta.persistence.*;

@Entity
public class MemberToken {

    @Id
    private String tokenValue;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MemberTokenType tokenType;

    @ManyToOne
    @JoinColumn(name = "studentId", nullable = false)
    private Member member;

}
