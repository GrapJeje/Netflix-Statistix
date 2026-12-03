package nl.jasonvanloon.netflixstatistix.seeders.utils;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;

import nl.jasonvanloon.netflixstatistix.seeders.*;

@Configuration
@RequiredArgsConstructor
public class BaseSeeder implements ApplicationRunner {
    final Logger log = LoggerFactory.getLogger(this.getClass());

    final GenreSeeder genreSeeder;
    final ProgramSeeder programSeeder;
    final EpisodeSeeder episodeSeeder;
    final AccountSeeder accountSeeder;
    final ProfileSeeder profileSeeder;
    final WatchHistorySeeder watchHistorySeeder;

    @Override
    public void run(@NonNull ApplicationArguments args) {
        log.info("Starting database seeding...");

        genreSeeder.run();
        programSeeder.run();
        episodeSeeder.run();
        accountSeeder.run();
        profileSeeder.run();
        watchHistorySeeder.run();

        log.info("Database seeding completed!");
    }
}