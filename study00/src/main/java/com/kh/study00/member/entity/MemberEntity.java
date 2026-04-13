package com.kh.study00.member.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "MEMBER")
@Builder
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MemberEntity {

    @Id
    @GeneratedValue(generator = "seq_member_gen", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(sequenceName = "SEQ_MEMBER", name = "seq_member_gen", allocationSize = 1)
    private Long id;

    @Column(nullable = false, length = 100, unique = true)
    private String username;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(nullable = false, length = 100, unique = true)
    private String nick;

    @Column(nullable = false, length = 1)
    protected String delYn;

    @Column(nullable = false, updatable = false)
    protected LocalDateTime createdAt;

    protected LocalDateTime modifiedAt;
}