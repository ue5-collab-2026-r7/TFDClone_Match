package com.tfdclone.tfdclone_match.domain.user.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment
    private Long id;

    @Column(length = 16, nullable = false)
    private String nickname;

    @Column(length = 4, nullable = false)
    private String tag;

    @Column(length = 36, nullable = false, unique = true)
    private String token;

    private LocalDateTime createAt;
    private LocalDateTime lastSeenAt;
}
