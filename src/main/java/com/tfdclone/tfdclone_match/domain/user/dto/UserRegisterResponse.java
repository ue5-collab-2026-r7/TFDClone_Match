package com.tfdclone.tfdclone_match.domain.user.dto;

import com.tfdclone.tfdclone_match.domain.user.entity.User;

/*
닉네임 등록 응답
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
