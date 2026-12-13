package nl.jasonvanloon.netflixstatistix.config;

import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.interceptors.AuthInterceptor;
import nl.jasonvanloon.netflixstatistix.interceptors.ProfileInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@RequiredArgsConstructor
@Configuration
public class WebConfig implements WebMvcConfigurer {
    final AuthInterceptor authInterceptor;
    final ProfileInterceptor profileInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // URLs that are reachable without logging in
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/register", "/css/**", "/js/**", "/images/**");

        // URLs that are reachable without a selected profile
        registry.addInterceptor(profileInterceptor)
                .excludePathPatterns(
                        "/login", "/register", "/logout",
                        "/profiles", "/profile/**",
                        "/account/delete",
                        "/error"
                );
    }
}