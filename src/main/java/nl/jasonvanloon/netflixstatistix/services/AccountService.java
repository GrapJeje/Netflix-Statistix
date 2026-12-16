package nl.jasonvanloon.netflixstatistix.services;

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.repositories.ProfileRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {
    final ProfileRepository profileRepository;
    final SessionService sessionService;

    public @Nullable Account getAccount(HttpServletRequest request) {
        String token = sessionService.getTokenFromCookies(request);

        if (token == null) return null;

        Account account = sessionService.getAccountFromSession(token);

        // If the account does not exist, invalidate the session
        if (account == null) {
            sessionService.invalidateSession(token);
            return null;
        }

        return account;
    }

    public @Nullable Profile getProfile(HttpServletRequest request) {
        // First we validate if the account exists
        if (this.getAccount(request) == null) return null;

        String selectedProfile;
    }
}
