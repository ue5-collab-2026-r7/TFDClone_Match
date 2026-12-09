package com.tfdclone.tfdclone_match.global.auth;

import com.tfdclone.tfdclone_match.domain.user.entity.User;
import com.tfdclone.tfdclone_match.domain.user.repository.UserRepository;
import com.tfdclone.tfdclone_match.global.exception.BusinessException;
import com.tfdclone.tfdclone_match.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

/*
@CurrentUser Long userId 파라미터를 채워주는 리졸버.
X-User-Token 헤더 -> users.token 조회 -> userId 반환.
토큰이 없거나 틀리면 컨트롤러에 도달하기 전에 401.
*/
@Component
@RequiredArgsConstructor
public class CurrentUserArgumentResolver implements HandlerMethodArgumentResolver {

    public static final String TOKEN_HEADER = "X-User-Token";

    private final UserRepository userRepository;

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(CurrentUser.class)
                && parameter.getParameterType().equals(Long.class);
    }

    @Override
    public Long resolveArgument(MethodParameter parameter,
                                ModelAndViewContainer mavContainer,
                                NativeWebRequest webRequest,
                                WebDataBinderFactory binderFactory) {
        String token = webRequest.getHeader(TOKEN_HEADER);
        if (!StringUtils.hasText(token)) {
            throw new BusinessException(ErrorCode.TOKEN_MISSING);
        }

        return userRepository.findByToken(token.trim())
                .map(User::getId)
                .orElseThrow(() -> new BusinessException(ErrorCode.INVALID_TOKEN));
    }
}
