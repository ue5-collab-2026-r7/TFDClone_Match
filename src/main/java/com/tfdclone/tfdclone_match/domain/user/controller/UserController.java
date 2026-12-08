package com.tfdclone.tfdclone_match.domain.user.controller;

import com.tfdclone.tfdclone_match.domain.user.dto.UserRegisterRequest;
import com.tfdclone.tfdclone_match.domain.user.dto.UserRegisterResponse;
import com.tfdclone.tfdclone_match.domain.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
}
