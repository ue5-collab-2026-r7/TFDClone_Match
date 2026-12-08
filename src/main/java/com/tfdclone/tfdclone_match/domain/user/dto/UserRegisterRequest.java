package com.tfdclone.tfdclone_match.domain.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/*
닉네임 등록요청
*/
public record UserRegisterRequest(
        @NotBlank(message = "닉네임을 입력해주세요.")
        @Pattern(regexp = "^[가-힣a-zA-Z0-9]{2,16}$",
                 message = "닉네임은 한글/영문/숫자 2~16자만 가능합니다.")
        String nickname
) {
}
