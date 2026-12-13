package nl.jasonvanloon.netflixstatistix.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Getter
@Setter
public class WatchHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "profile_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    Profile profile;

    @ManyToOne
    @JoinColumn(name = "program_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    Program program;

    @ManyToOne
    @JoinColumn(name = "episode_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    Episode episode;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("100.0")
    Double watchPercentage;
}