package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import nl.jasonvanloon.netflixstatistix.models.Genre;
import nl.jasonvanloon.netflixstatistix.repositories.GenreRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GenreSeeder extends Seeder {
    final GenreRepository genreRepository;

    @Override
    public void run() {
        if (genreRepository.count() > 0) return;

        List<Genre> genres = List.of(
                this.create("Action"),
                this.create("Adventure"),
                this.create("Animation"),
                this.create("Comedy"),
                this.create("Crime"),
                this.create("Documentary"),
                this.create("Drama"),
                this.create("Fantasy"),
                this.create("Horror"),
                this.create("Romance"),
                this.create("Science Fiction"),
                this.create("Thriller"),
                this.create("Mystery"),
                this.create("Family"),
                this.create("War")
        );

        genreRepository.saveAll(genres);

        log.info("Seeded {} genres.", genres.size());
    }

    Genre create(String name) {
        Genre genre = new Genre();
        genre.setName(name);
        return genre;
    }
}