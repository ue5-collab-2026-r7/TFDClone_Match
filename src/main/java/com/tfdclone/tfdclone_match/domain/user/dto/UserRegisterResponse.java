package com.tfdclone.tfdclone_match.domain.user.dto;

import com.tfdclone.tfdclone_match.domain.user.entity.User;

/**
 * 닉네임 등록 응답. 클라이언트는 token 을 SaveGame 에 저장해두고
 * 이후 요청마다 X-User-Token 헤더로 보낸다.
 */
public record UserRegisterResponse(
        Long userId,
        String nickname,
        String tag,
        String displayName,
        String token
) {
    public static UserRegisterResponse from(User user) {
        return new UserRegisterResponse(
                user.getId(),
                user.getNickname(),
                user.getTag(),
                user.getNickname() + "#" + user.getTag(),
                user.getToken()
        );
    }
}
