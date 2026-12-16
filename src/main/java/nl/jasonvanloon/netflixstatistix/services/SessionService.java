package nl.jasonvanloon.netflixstatistix.services;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.models.Session;
import nl.jasonvanloon.netflixstatistix.repositories.ProfileRepository;
import nl.jasonvanloon.netflixstatistix.repositories.SessionRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionService {
    final SessionRepository sessionRepository;
    final ProfileRepository profileRepository;

    public Session createSession(@NotNull Account account, @Nullable Profile profile) {
        // Create the new session
        Session session = new Session();

        UUID uuid = UUID.randomUUID();
        session.setUuid(uuid);
        session.setAccount(account);
        session.setProfile(profile);
        session.setValidUntil(LocalDateTime.now().plusDays(1)); // Session is valid for one day

        // Save to DB
        sessionRepository.save(session);
        return session;
    }

    public void invalidateSession(String token) {
        Optional<Session> sessionOptional = sessionRepository.getSessionsByUuid(UUID.fromString(token));
        // Check if the session exists
        if (sessionOptional.isEmpty()) return;

        // Delete from DB
        sessionRepository.delete(sessionOptional.get());
    }

    public boolean isValidSession(String token) {
        try {
            Optional<Session> sessionOptional = sessionRepository.getSessionsByUuid(UUID.fromString(token));
            // Check if the session exists and if it is still time valid
            return sessionOptional.map(session -> session.getValidUntil()
                    .isAfter(LocalDateTime.now())).orElse(false);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public @Nullable String getTokenFromCookies(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        String token = null;
        if (cookies != null) {
            // Check if you have a running session
            for (Cookie cookie : cookies) {
                if (!cookie.getName().equals("token")) continue;

                token = cookie.getValue();
            }
        }

        return token;
    }

    @Nullable Long getSelectedProfileFromCookies(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        String token = null;
        if (cookies != null) {
            // Check if you have a running session
            for (Cookie cookie : cookies) {
                if (!cookie.getName().equals("selected_profile")) continue;

                token = cookie.getValue();
            }
        }

        // If the token is not valid, return early
        if (token == null) return null;

        // Format the string to an int
        Long id;
        try {
            id = Long.parseLong(token);
        } catch (NumberFormatException ex) {
            System.out.println("Invalid selected_profile found!");
            return null;
        }

        return id;
    }

    public @Nullable Account getAccountFromSession(String token) {
        Optional<Session> session = sessionRepository.getSessionsByUuid(UUID.fromString(token));
        return session.map(Session::getAccount).orElse(null);
    }

    public @Nullable Profile getSelectedProfile(HttpServletRequest request) {
        Long selectedProfileId = this.getSelectedProfileFromCookies(request);
        if (selectedProfileId == null) return null; // Only allow valid profileId's

        return profileRepository.getReferenceById(selectedProfileId);
    }

    @Scheduled(fixedRate = 300000)
    public void cleanupSessions() {
        sessionRepository.deleteExpiredSessions(LocalDateTime.now());
    }
}
