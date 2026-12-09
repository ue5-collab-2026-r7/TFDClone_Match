package com.tfdclone.tfdclone_match.domain.user.dto;

import com.tfdclone.tfdclone_match.domain.user.entity.User;

/*
내 정보 조회 응답. 토큰은 클라이언트가 이미 갖고 있으므로 다시 내려주지 않는다.
*/
public record UserMeResponse(
        Long userId,
        String nickname,
        String tag,
        String displayName
) {
    public static UserMeResponse from(User user) {
        return new UserMeResponse(
                user.getId(),
                user.getNickname(),
                user.getTag(),
                user.getNickname() + "#" + user.getTag()
        );
    }
}
