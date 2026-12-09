package com.tfdclone.tfdclone_match.domain.user.service;

import com.tfdclone.tfdclone_match.domain.user.dto.UserMeResponse;
import com.tfdclone.tfdclone_match.domain.user.dto.UserRegisterResponse;
import com.tfdclone.tfdclone_match.domain.user.entity.User;
import com.tfdclone.tfdclone_match.domain.user.repository.UserRepository;
import com.tfdclone.tfdclone_match.global.exception.BusinessException;
import com.tfdclone.tfdclone_match.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private static final int MAX_TAG_ATTEMPTS = 10;

    private final UserRepository userRepository;
    private final TagGenerator tagGenerator;

    /*
    닉네임 등록 + 태그 발급.
    @Transactional 을 일부러 안 붙임: UNIQUE 충돌 시 트랜잭션이 rollback-only 가 되어 재시도가 불가능해지므로
    saveAndFlush() 가 시도마다 자기 트랜잭션을 쓰게 한다.
    */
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
        throw new BusinessException(ErrorCode.TAG_EXHAUSTED);
    }

    /*
    내 정보 조회. 호출될 때마다 lastSeenAt 갱신.
    save() 없이 값만 바꿔도 트랜잭션 종료 시 변경 감지(dirty checking)로 UPDATE 된다.
    */
    @Transactional
    public UserMeResponse getMe(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.INVALID_TOKEN));
        user.updateLastSeen();
        return UserMeResponse.from(user);
    }
}
