package nl.jasonvanloon.netflixstatistix.controllers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Session;
import nl.jasonvanloon.netflixstatistix.repositories.AccountRepository;
import nl.jasonvanloon.netflixstatistix.services.SessionService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class AuthController {
    final AccountRepository repository;
    final SessionService sessionService;

    @GetMapping("/login")
    public String index(Model model) {
        model.addAttribute("accounts", repository.findAll());

        return "auth/login";
    }

    @GetMapping("/register")
    public String register() {
        return "auth/register";
    }

    @PostMapping("/login")
    public void login(@RequestParam Long accountId, HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();

        // Users that are logged in, cannot be logged in again
        if (this.isLoggedIn(request)) {
            response.setHeader("HX-Redirect", "/");
            return;
        }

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
    }

    @PostMapping("/logout")
    public void logout(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();

        // Users that are not logged in, cannot be logged out
        if (!this.isLoggedIn(request)) {
            response.setHeader("HX-Redirect", "/login");
            return;
        }

        if (cookies != null) {
            // Check if you have a running session
            for (Cookie cookie : cookies) {
                if (!cookie.getName().equals("token")) continue;

                String token = cookie.getValue();
                sessionService.invalidateSession(token);
            }
        }

        response.setHeader("HX-Redirect", "/login");
    }

    @PostMapping("/register")
    public String createAccount(@Valid @ModelAttribute Account account, BindingResult bindingResult, HttpServletRequest request, HttpServletResponse response, Model model) {

        // Users that are logged in, cannot register a new account
        if (this.isLoggedIn(request)) {
            response.setHeader("HX-Redirect", "/");
            return "index";
        }

        // Validation errors
        if (bindingResult.hasErrors()) {
            model.addAttribute("error", "Vul een geldige naam en adres in");
            model.addAttribute("name", account.getName());
            model.addAttribute("address", account.getAddress());

            return "auth/register :: form";
        }

        // Check if the account name is already taken
        try {
            repository.save(account);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Deze accountnaam bestaat al");
            model.addAttribute("name", account.getName());
            model.addAttribute("address", account.getAddress());

            return "auth/register :: form";
        }

        // Create a new session for the newly created account
        this.login(account.getId(), request, response);
        return "index";
    }

    boolean isLoggedIn(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            // Check if you have a running session
            for (Cookie cookie : cookies) {
                if (!cookie.getName().equals("token")) continue;

                String token = cookie.getValue();
                return sessionService.isValidSession(token);
            }
        }

        return false;
    }
}
