package nl.jasonvanloon.netflixstatistix.controllers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Session;
import nl.jasonvanloon.netflixstatistix.repositories.AccountRepository;
import nl.jasonvanloon.netflixstatistix.services.SessionService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class LoginController {
    final AccountRepository repository;
    final SessionService sessionService;

    @GetMapping("/login")
    public String index(Model model) {
        model.addAttribute("accounts", repository.findAll());

        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam Long accountId, HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            // Check if you have a running session
            for (Cookie cookie : cookies) {
                if (!cookie.getName().equals("token")) continue;

                String token = cookie.getValue();
                sessionService.invalidateSession(token);
            }
        }

        Account account = repository.findById(accountId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Session newSession = sessionService.createSession(account, null);

        // Create a new cookie
        Cookie cookie = new Cookie("token", newSession.getUuid().toString());
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(Math.max(0, (int) Duration.between(LocalDateTime.now(), newSession.getValidUntil()).getSeconds()));
        response.addCookie(cookie);

        response.setHeader("HX-Redirect", "/");
        return null;
    }
}
