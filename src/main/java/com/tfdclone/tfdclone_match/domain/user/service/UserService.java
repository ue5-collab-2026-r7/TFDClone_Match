package com.tfdclone.tfdclone_match.domain.user.service;

import com.tfdclone.tfdclone_match.domain.user.dto.UserRegisterResponse;
import com.tfdclone.tfdclone_match.domain.user.entity.User;
import com.tfdclone.tfdclone_match.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private static final int MAX_TAG_ATTEMPTS = 10;

    private final UserRepository userRepository;
    private final TagGenerator tagGenerator;

    public UserRegisterResponse register(String nickname) {
        for (int attempt = 1; attempt <= MAX_TAG_ATTEMPTS; attempt++) {
            String tag = tagGenerator.generate();

            if (userRepository.existsByNicknameAndTag(nickname, tag)) {
                continue;
            }

            User user = User.builder()
                    .nickname(nickname)
                    .tag(tag)
                    .token(UUID.randomUUID().toString())
                    .build();

            try {
                User saved = userRepository.saveAndFlush(user);
                return UserRegisterResponse.from(saved);
            } catch (DataIntegrityViolationException e) {
                log.debug("태그 충돌로 재시도 nickname={}, tag={}, attempt={}", nickname, tag, attempt);
            }
        }
        throw new IllegalStateException("태그 발급 실패: '" + nickname + "' 닉네임 사용자가 너무 많습니다.");
    }
}