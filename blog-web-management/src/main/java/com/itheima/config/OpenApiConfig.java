package com.itheima.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Knife4j / OpenAPI 3 配置
 * 访问地址：http://localhost:8082/doc.html
 */
@Configuration
public class OpenApiConfig {

    private static final String AUTH_HEADER = "token";

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("个人博客 API")
                        .version("1.0.0")
                        .description("基于 Spring Boot 3.2 + MyBatis + JWT 的个人博客系统接口文档")
                        .contact(new Contact().name("博主")))
                // 全局声明：除登录外，大部分接口都需要 token
                .addSecurityItem(new SecurityRequirement().addList(AUTH_HEADER))
                .schemaRequirement(AUTH_HEADER, new SecurityScheme()
                        .type(SecurityScheme.Type.APIKEY)
                        .in(SecurityScheme.In.HEADER)
                        .name(AUTH_HEADER)
                        .description("登录后返回的 JWT token，接口请求头携带"));
    }
}
