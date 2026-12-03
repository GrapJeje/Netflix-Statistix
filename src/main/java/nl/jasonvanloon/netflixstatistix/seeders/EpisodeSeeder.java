package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import nl.jasonvanloon.netflixstatistix.models.Episode;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.repositories.EpisodeRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EpisodeSeeder extends Seeder {
    final EpisodeRepository episodeRepository;
    final ProgramRepository programRepository;

    @Override
    public void run() {
        if (episodeRepository.count() > 0) return;

        List<Episode> episodes = new ArrayList<>();

        this.addEpisodes(episodes, "Stranger Things",
                "The Vanishing", "The Other Side", "The Upside Down", "The Final Experiment");

        this.addEpisodes(episodes, "Breaking Bad",
                "Pilot", "Cat's in the Bag", "And the Bag's in the River", "Cancer Man");

        this.addEpisodes(episodes, "Brooklyn Nine-Nine",
                "Pilot", "The Tagger", "The Slump", "M.E. Time");

        this.addEpisodes(episodes, "The Witcher",
                "The End's Beginning", "Four Marks", "Betrayer Moon", "Of Banquets, Bastards and Burials");

        this.addEpisodes(episodes, "Undercover",
                "De Ontmoeting", "De Operatie", "Vertrouwen", "De Afrekening");

        this.addEpisodes(episodes, "The Last Kingdom",
                "The Last Kingdom", "Episode Two", "Episode Three", "Episode Four");

        this.addEpisodes(episodes, "Planet Earth",
                "From Pole to Pole", "Mountains", "Fresh Water", "Caves");

        this.addEpisodes(episodes, "The Office",
                "Pilot", "Diversity Day", "Health Care", "The Alliance");

        this.addEpisodes(episodes, "Dark",
                "Secrets", "Lies", "Past and Present", "Double Lives");

        this.addEpisodes(episodes, "Wednesday",
                "Wednesday's Child Is Full of Woe", "Woe Is the Loneliest Number",
                "Friend or Woe", "Woe What a Night");

        episodeRepository.saveAll(episodes);

        log.info("Seeded {} episodes.", episodes.size());
    }

    void addEpisodes(List<Episode> episodes, String programName, String... names) {
        Program program = programRepository.findAll().stream()
                .filter(p -> p.getName().equals(programName))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Program not found: " + programName));

        int index = 1;

        for (String name : names) {
            Episode episode = new Episode();

            episode.setProgram(program);
            episode.setName("S01E" + String.format("%02d", index++) + " - " + name);
            episode.setDuration(35L + (index * 3L));

            episodes.add(episode);
        }
    }
}