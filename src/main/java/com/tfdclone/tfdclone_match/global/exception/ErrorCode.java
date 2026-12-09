package com.tfdclone.tfdclone_match.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "잘못된 요청입니다."),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 내부 오류입니다."),

    TOKEN_MISSING(HttpStatus.UNAUTHORIZED, "X-User-Token 헤더가 없습니다."),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "유효하지 않은 토큰입니다. 닉네임을 다시 등록해주세요."),

    TAG_EXHAUSTED(HttpStatus.CONFLICT, "해당 닉네임 사용자가 너무 많아 태그를 발급할 수 없습니다.");

    private final HttpStatus status;
    private final String message;
}