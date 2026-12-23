package com.example.SpringInterceptors.config;

import com.example.SpringInterceptors.interceptor.AuthenticationInterceptor;
import com.example.SpringInterceptors.interceptor.AuthorizationInterceptor;
import com.example.SpringInterceptors.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    public LoggingInterceptor loggingInterceptor;

    public AuthenticationInterceptor authenticationInterceptor;

    public AuthorizationInterceptor authorizationInterceptor;

    public WebConfig(LoggingInterceptor loggingInterceptor,
                     AuthenticationInterceptor authenticationInterceptor,
                     AuthorizationInterceptor authorizationInterceptor){
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry interceptorRegistry){
        interceptorRegistry.addInterceptor(authenticationInterceptor)
                                .addPathPatterns("/api/**")
                                 .excludePathPatterns("/auth/login", "api/public/**").order(1);

        interceptorRegistry.addInterceptor(loggingInterceptor)
                            .order(3);

        interceptorRegistry.addInterceptor(authorizationInterceptor)
                        .order(3);
    }
}
