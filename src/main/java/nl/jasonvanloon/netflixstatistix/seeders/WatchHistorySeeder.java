package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import nl.jasonvanloon.netflixstatistix.models.Episode;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.models.WatchHistory;
import nl.jasonvanloon.netflixstatistix.repositories.EpisodeRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProfileRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.repositories.WatchHistoryRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class WatchHistorySeeder extends Seeder {
    final WatchHistoryRepository watchHistoryRepository;
    final ProfileRepository profileRepository;
    final ProgramRepository programRepository;
    final EpisodeRepository episodeRepository;

    final Random random = new Random(42);

    @Override
    public void run() {
        if (watchHistoryRepository.count() > 0) return;

        List<Profile> profiles = profileRepository.findAll();
        List<Program> programs = programRepository.findAll();
        List<Episode> episodes = episodeRepository.findAll();

        List<WatchHistory> history = new ArrayList<>();

        for (Profile profile : profiles) {
            List<Program> availablePrograms = new ArrayList<>(programs);

            // Each profile watches six different programs
            for (int i = 0; i < 6 && !availablePrograms.isEmpty(); i++) {
                Program program = availablePrograms.remove(
                        random.nextInt(availablePrograms.size())
                );

                WatchHistory watchHistory = new WatchHistory();

                watchHistory.setProfile(profile);
                watchHistory.setProgram(program);

                if (program.getType() == Program.ProgramType.SERIES) {
                    List<Episode> programEpisodes = episodes.stream()
                            .filter(e -> e.getProgram().getId().equals(program.getId()))
                            .toList();

                    if (!programEpisodes.isEmpty()) {
                        Episode episode = programEpisodes.get(
                                random.nextInt(programEpisodes.size())
                        );

                        watchHistory.setEpisode(episode);
                    }
                }

                // Random percentage between 10% and 100%
                watchHistory.setWatchPercentage(
                        (double) random.nextInt(10, 101)
                );

                history.add(watchHistory);
            }
        }

        watchHistoryRepository.saveAll(history);

        log.info("Seeded {} watch history records.", history.size());
    }
}