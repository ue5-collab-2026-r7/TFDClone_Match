package com.tfdclone.tfdclone_match.domain.user.repository;

import com.tfdclone.tfdclone_match.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByToken(String token);
    boolean existsByNicknameAndTag(String nickname, String tag);
    Optional<User> findByNicknameAndTag(String nickname, String tag);
    List<User> findByNickname(String nickname);
}
