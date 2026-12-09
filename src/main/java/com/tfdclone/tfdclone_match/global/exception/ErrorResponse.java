package com.tfdclone.tfdclone_match.global.exception;

public record ErrorResponse(String code, String message) {

    /*
    공통에러
    */
    public static ErrorResponse of(ErrorCode errorCode)
    {
        return new ErrorResponse(errorCode.name(), errorCode.getMessage());
    }

    /*
    자세한 에러
    */
    public static ErrorResponse of(ErrorCode errorCode, String message)
    {
        return new ErrorResponse(errorCode.name(), message);
    }
}
