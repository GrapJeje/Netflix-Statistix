package nl.jasonvanloon.netflixstatistix.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.repositories.AccountRepository;
import nl.jasonvanloon.netflixstatistix.services.CookieService;
import nl.jasonvanloon.netflixstatistix.services.SessionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AccountController {
    final AccountRepository accountRepository;
    final SessionService sessionService;

    @PostMapping("/account/delete")
    public void delete(HttpServletRequest request, HttpServletResponse response) {
        String token = sessionService.getTokenFromCookies(request);

        // Only a valid session may delete its own account
        Account account = token != null && sessionService.isValidSession(token)
                ? sessionService.getAccountFromSession(token)
                : null;

        if (account == null) {
            response.setHeader("HX-Redirect", "/login");
            return;
        }

        // Profiles and sessions are removed by the database cascade
        accountRepository.delete(account);

        CookieService.removeCookie(request, response, "selected_profile");
        CookieService.removeCookie(request, response, "token");

        response.setHeader("HX-Redirect", "/login");
    }
}