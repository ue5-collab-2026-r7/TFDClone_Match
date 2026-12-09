package com.tfdclone.tfdclone_match.global.config;

import com.tfdclone.tfdclone_match.global.auth.CurrentUserArgumentResolver;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
Swagger 우측 상단 [Authorize] 에 토큰을 넣으면
모든 요청에 X-User-Token 헤더가 자동으로 붙는다.
*/
@Configuration
public class OpenApiConfig {

    private static final String SCHEME_NAME = "UserToken";

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("TFDClone Match API")
                        .version("v1")
                        .description("닉네임#태그, 파티, 모집, 보스전 매칭"))
                .components(new Components().addSecuritySchemes(SCHEME_NAME,
                        new SecurityScheme()
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)
                                .name(CurrentUserArgumentResolver.TOKEN_HEADER)))
                .addSecurityItem(new SecurityRequirement().addList(SCHEME_NAME));
    }
}
