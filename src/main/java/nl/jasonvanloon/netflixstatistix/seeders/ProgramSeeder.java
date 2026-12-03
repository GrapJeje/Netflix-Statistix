package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import nl.jasonvanloon.netflixstatistix.models.Genre;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.repositories.GenreRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProgramSeeder extends Seeder {
    final ProgramRepository programRepository;
    final GenreRepository genreRepository;

    @Override
    public void run() {
        if (programRepository.count() > 0) return;

        List<Program> programs = List.of(
                // Movies
                this.create("Inception", Program.ProgramType.MOVIE, 148, 12, "en", "inception.jpg",
                        "Science Fiction", "Thriller", "Action"),

                this.create("Interstellar", Program.ProgramType.MOVIE, 169, 12, "en", "interstellar.jpg",
                        "Science Fiction", "Drama", "Adventure"),

                this.create("The Dark Knight", Program.ProgramType.MOVIE, 152, 16, "en", "dark-knight.jpg",
                        "Action", "Crime", "Drama"),

                this.create("The Hangover", Program.ProgramType.MOVIE, 100, 16, "en", "hangover.jpg",
                        "Comedy"),

                this.create("The Conjuring", Program.ProgramType.MOVIE, 112, 16, "en", "conjuring.jpg",
                        "Horror", "Mystery"),

                this.create("The Notebook", Program.ProgramType.MOVIE, 123, 12, "en", "notebook.jpg",
                        "Romance", "Drama"),

                this.create("Spider-Man: Into the Spider-Verse", Program.ProgramType.MOVIE, 117, 6, "en", "spiderverse.jpg",
                        "Animation", "Action", "Adventure"),

                this.create("The Shawshank Redemption", Program.ProgramType.MOVIE, 142, 16, "en", "shawshank.jpg",
                        "Drama", "Crime"),

                this.create("Jurassic Park", Program.ProgramType.MOVIE, 127, 12, "en", "jurassic-park.jpg",
                        "Adventure", "Science Fiction"),

                this.create("The Grand Budapest Hotel", Program.ProgramType.MOVIE, 99, 12, "en", "grand-budapest.jpg",
                        "Comedy", "Adventure"),

                this.create("De Marathon", Program.ProgramType.MOVIE, 107, 12, "nl", "de-marathon.jpg",
                        "Comedy", "Drama"),

                this.create("De Slag om de Schelde", Program.ProgramType.MOVIE, 124, 16, "nl", "slag-om-de-schelde.jpg",
                        "War", "Drama", "Action"),

                this.create("Code Zero", Program.ProgramType.MOVIE, 115, 12, "en", "code-zero.jpg",
                        "Science Fiction", "Thriller"),

                this.create("De Laatste Trein", Program.ProgramType.MOVIE, 98, 12, "nl", "laatste-trein.jpg",
                        "Drama", "Mystery"),

                this.create("The Lost Expedition", Program.ProgramType.MOVIE, 132, 12, "en", "lost-expedition.jpg",
                        "Adventure", "Mystery"),

                // Series
                this.create("Stranger Things", Program.ProgramType.SERIES, null, 16, "en", "stranger-things.jpg",
                        "Science Fiction", "Horror", "Drama"),

                this.create("Breaking Bad", Program.ProgramType.SERIES, null, 16, "en", "breaking-bad.jpg",
                        "Crime", "Drama", "Thriller"),

                this.create("Brooklyn Nine-Nine", Program.ProgramType.SERIES, null, 12, "en", "brooklyn-99.jpg",
                        "Comedy", "Crime"),

                this.create("The Witcher", Program.ProgramType.SERIES, null, 16, "en", "witcher.jpg",
                        "Fantasy", "Action", "Adventure"),

                this.create("Undercover", Program.ProgramType.SERIES, null, 16, "nl", "undercover.jpg",
                        "Crime", "Thriller", "Drama"),

                this.create("The Last Kingdom", Program.ProgramType.SERIES, null, 16, "en", "last-kingdom.jpg",
                        "Action", "Drama", "War"),

                this.create("Planet Earth", Program.ProgramType.SERIES, null, 6, "en", "planet-earth.jpg",
                        "Documentary", "Family"),

                this.create("The Office", Program.ProgramType.SERIES, null, 12, "en", "the-office.jpg",
                        "Comedy", "Drama"),

                this.create("Dark", Program.ProgramType.SERIES, null, 16, "de", "dark.jpg",
                        "Science Fiction", "Mystery", "Thriller"),

                this.create("Wednesday", Program.ProgramType.SERIES, null, 12, "en", "wednesday.jpg",
                        "Fantasy", "Comedy", "Mystery")
        );

        programRepository.saveAll(programs);

        log.info("Seeded {} programs.", programs.size());
    }

    Program create(String name, Program.ProgramType type, Integer duration, Integer age,
                           String language, String imageName, String... genreNames) {
        Program program = new Program();

        program.setName(name);
        program.setType(type);
        program.setDuration(duration == null ? null : duration.longValue());
        program.setAge(age);
        program.setLanguage(language);
        program.setImageName(imageName);

        List<Genre> genres = genreRepository.findAll().stream()
                .filter(genre -> List.of(genreNames).contains(genre.getName()))
                .toList();

        program.setGenres(genres);

        return program;
    }
}