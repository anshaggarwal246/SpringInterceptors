package com.example.SpringInterceptors.config;

import com.example.SpringInterceptors.interceptor.AuthenticationInterceptor;
import com.example.SpringInterceptors.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    public LoggingInterceptor loggingInterceptor;

    public AuthenticationInterceptor authenticationInterceptor;

    public WebConfig(LoggingInterceptor loggingInterceptor,
                     AuthenticationInterceptor authenticationInterceptor){
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry interceptorRegistry){
        interceptorRegistry.addInterceptor(authenticationInterceptor)
                                .addPathPatterns("/api/**")
                                 .excludePathPatterns("/auth/login", "api/public/**").order(1);

        interceptorRegistry.addInterceptor(loggingInterceptor).order(2);


    }
}
