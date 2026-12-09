package com.tfdclone.tfdclone_match.domain.user.controller;

import com.tfdclone.tfdclone_match.domain.user.dto.UserMeResponse;
import com.tfdclone.tfdclone_match.domain.user.dto.UserRegisterRequest;
import com.tfdclone.tfdclone_match.domain.user.dto.UserRegisterResponse;
import com.tfdclone.tfdclone_match.domain.user.service.UserService;
import com.tfdclone.tfdclone_match.global.auth.CurrentUser;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /** 닉네임 등록 → 서버가 #태그와 토큰 발급 */
    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponse> register(@Valid @RequestBody UserRegisterRequest request) {
        UserRegisterResponse response = userService.register(request.nickname());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** 내 정보 조회 (X-User-Token 헤더 필요). 게임 시작 시 저장된 토큰이 유효한지 확인하는 용도 */
    @GetMapping("/me")
    public ResponseEntity<UserMeResponse> me(@Parameter(hidden = true) @CurrentUser Long userId) {
        return ResponseEntity.ok(userService.getMe(userId));
    }
}
