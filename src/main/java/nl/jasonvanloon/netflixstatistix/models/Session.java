package nl.jasonvanloon.netflixstatistix.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Session {

    @Id
    UUID uuid;

    @ManyToOne(optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    Account account;

    @ManyToOne()
    @JoinColumn(name = "profile_id")
    Profile profile;

    @NotNull
    LocalDateTime validUntil;
}