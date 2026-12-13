package nl.jasonvanloon.netflixstatistix.interceptors;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.repositories.ProfileRepository;
import nl.jasonvanloon.netflixstatistix.services.SessionService;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class ProfileInterceptor implements HandlerInterceptor {
    final ProfileRepository repository;
    final SessionService sessionService;

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) throws IOException {
        // Only guard controller methods, not static resources
        if (!(handler instanceof HandlerMethod)) return true;

        // Guests are handled by the controllers themselves
        String token = sessionService.getTokenFromCookies(request);
        if (token == null || !sessionService.isValidSession(token)) return true;

        Account account = sessionService.getAccountFromSession(token);
        if (account == null || this.hasSelectedProfile(request, account)) return true;

        // HTMX needs a header, a normal page load needs a real redirect
        if (request.getHeader("HX-Request") != null) {
            response.setHeader("HX-Redirect", "/profiles");
        } else {
            response.sendRedirect("/profiles");
        }

        return false;
    }

    private boolean hasSelectedProfile(HttpServletRequest request, Account account) {
        if (request.getCookies() == null) return false;

        for (Cookie cookie : request.getCookies()) {
            if (!cookie.getName().equals("selected_profile")) continue;

            // The cookie is client input, so verify the value and the owner
            try {
                return repository.existsByIdAndAccount(Long.parseLong(cookie.getValue()), account);
            } catch (NumberFormatException e) {
                return false;
            }
        }

        return false;
    }
}