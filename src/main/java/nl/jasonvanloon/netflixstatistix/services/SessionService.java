package nl.jasonvanloon.netflixstatistix.services;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.models.Session;
import nl.jasonvanloon.netflixstatistix.repositories.AccountRepository;
import nl.jasonvanloon.netflixstatistix.repositories.SessionRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionService {
    final SessionRepository sessionRepository;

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

    @Scheduled(fixedRate = 300000)
    public void cleanupSessions() {
        sessionRepository.deleteExpiredSessions(LocalDateTime.now());
    }
}
