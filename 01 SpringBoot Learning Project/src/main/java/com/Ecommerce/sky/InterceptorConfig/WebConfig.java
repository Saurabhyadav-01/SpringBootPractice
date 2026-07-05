package com.Ecommerce.sky.InterceptorConfig;

import com.Ecommerce.sky.Interceptor.AuthenticationInterceptor;
import com.Ecommerce.sky.Interceptor.AuthorizationInterceptor;
import com.Ecommerce.sky.Interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // METHODS KO OBJECT CHAHIYE TOH SAB INTERCEPTORS KO INJECT KARENGE....
    public LoggingInterceptor loggingInterceptor;
    public AuthenticationInterceptor authenticationInterceptor;
    public AuthorizationInterceptor authorizationInterceptor;

    public WebConfig(LoggingInterceptor loggingInterceptor,
                     AuthenticationInterceptor authenticationInterceptor,
                     AuthorizationInterceptor authorizationInterceptor) {
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authenticationInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/auth/login", "api/public/**")
                .order(1);

//        YAHA HAM AHAR INTERCEPTOR KO ADD KAR SAKTE HAI AND UNKO INCLUDE,EXCLUDE ORDER NUMBER DE SAKTE HAI

        registry.addInterceptor(loggingInterceptor)
                .order(3);

        registry.addInterceptor(authorizationInterceptor)
                .order(2);
    }
}
