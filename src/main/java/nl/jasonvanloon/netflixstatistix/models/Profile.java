package nl.jasonvanloon.netflixstatistix.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @NotBlank
    @Size(max = 255)
    String name;

    @Min(1900)
    @Max(2026)
    @NotNull
    Integer birthYear;

    @ManyToOne(optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    Account account;

    @OneToMany(mappedBy = "profile")
    List<WatchHistory> watchHistory = new ArrayList<>();

    @OneToMany(mappedBy = "profile")
    List<Session> sessions = new ArrayList<>();

    public Integer getAge() {
        return Year.now().getValue() - birthYear;
    }
}