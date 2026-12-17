package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Genre;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.repositories.GenreRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;
import org.springframework.stereotype.Component;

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
                this.create("Inception", Program.ProgramType.MOVIE, 148, 12, "en", "inception.jpg", "Science Fiction", "Thriller", "Action"),
                this.create("Interstellar", Program.ProgramType.MOVIE, 169, 12, "en", "interstellar.jpg", "Science Fiction", "Drama", "Adventure"),
                this.create("The Dark Knight", Program.ProgramType.MOVIE, 152, 16, "en", "dark-knight.jpg", "Action", "Crime", "Drama"),
                this.create("The Hangover", Program.ProgramType.MOVIE, 100, 16, "en", "hangover.jpg", "Comedy"),
                this.create("The Conjuring", Program.ProgramType.MOVIE, 112, 16, "en", "conjuring.jpg", "Horror", "Mystery"),
                this.create("The Notebook", Program.ProgramType.MOVIE, 123, 12, "en", "notebook.jpg", "Romance", "Drama"),
                this.create("Spider-Man: Into the Spider-Verse", Program.ProgramType.MOVIE, 117, 6, "en", "spiderverse.jpg", "Animation", "Action", "Adventure"),
                this.create("The Shawshank Redemption", Program.ProgramType.MOVIE, 142, 16, "en", "shawshank.jpg", "Drama", "Crime"),
                this.create("Jurassic Park", Program.ProgramType.MOVIE, 127, 12, "en", "jurassic-park.jpg", "Adventure", "Science Fiction"),
                this.create("The Grand Budapest Hotel", Program.ProgramType.MOVIE, 99, 12, "en", "grand-budapest.jpg", "Comedy", "Adventure"),
                this.create("De Marathon", Program.ProgramType.MOVIE, 107, 12, "nl", "de-marathon.jpg", "Comedy", "Drama"),
                this.create("De Slag om de Schelde", Program.ProgramType.MOVIE, 124, 16, "nl", "slag-om-de-schelde.jpg", "War", "Drama", "Action"),
                this.create("Code Zero", Program.ProgramType.MOVIE, 115, 12, "en", "code-zero.jpg", "Science Fiction", "Thriller"),
                this.create("De Laatste Trein", Program.ProgramType.MOVIE, 98, 12, "nl", "laatste-trein.jpg", "Drama", "Mystery"),
                this.create("The Lost Expedition", Program.ProgramType.MOVIE, 132, 12, "en", "lost-expedition.jpg", "Adventure", "Mystery"),
                this.create("The Matrix", Program.ProgramType.MOVIE, 136, 16, "en", "matrix.jpg", "Science Fiction", "Action"),
                this.create("Gladiator", Program.ProgramType.MOVIE, 155, 16, "en", "gladiator.jpg", "Action", "Drama", "Adventure"),
                this.create("Titanic", Program.ProgramType.MOVIE, 195, 12, "en", "titanic.jpg", "Romance", "Drama"),
                this.create("Toy Story", Program.ProgramType.MOVIE, 81, 6, "en", "toy-story.jpg", "Animation", "Family", "Comedy"),
                this.create("Shrek", Program.ProgramType.MOVIE, 90, 6, "en", "shrek.jpg", "Animation", "Family", "Comedy"),
                this.create("Finding Nemo", Program.ProgramType.MOVIE, 100, 6, "en", "finding-nemo.jpg", "Animation", "Family", "Adventure"),
                this.create("Spirited Away", Program.ProgramType.MOVIE, 125, 9, "ja", "spirited-away.jpg", "Animation", "Fantasy", "Adventure"),
                this.create("Parasite", Program.ProgramType.MOVIE, 132, 16, "ko", "parasite.jpg", "Thriller", "Drama", "Comedy"),
                this.create("Get Out", Program.ProgramType.MOVIE, 104, 16, "en", "get-out.jpg", "Horror", "Mystery", "Thriller"),
                this.create("Dune", Program.ProgramType.MOVIE, 155, 12, "en", "dune.jpg", "Science Fiction", "Adventure"),
                this.create("Oppenheimer", Program.ProgramType.MOVIE, 180, 16, "en", "oppenheimer.jpg", "Drama", "War"),
                this.create("La La Land", Program.ProgramType.MOVIE, 128, 6, "en", "la-la-land.jpg", "Romance", "Drama", "Comedy"),
                this.create("Superbad", Program.ProgramType.MOVIE, 113, 16, "en", "superbad.jpg", "Comedy"),
                this.create("Zwartboek", Program.ProgramType.MOVIE, 145, 16, "nl", "zwartboek.jpg", "War", "Thriller", "Drama"),
                this.create("New Kids Turbo", Program.ProgramType.MOVIE, 84, 16, "nl", "new-kids-turbo.jpg", "Comedy"),
                this.create("Nachtdienst in Breda", Program.ProgramType.MOVIE, 104, 16, "nl", "nachtdienst-breda.jpg", "Crime", "Thriller"),
                this.create("De Vergeten Polder", Program.ProgramType.MOVIE, 111, 16, "nl", "vergeten-polder.jpg", "Horror", "Mystery"),
                this.create("Kaas en Koning", Program.ProgramType.MOVIE, 93, 6, "nl", "kaas-en-koning.jpg", "Comedy", "Family"),
                this.create("Liefde op Lijn 4", Program.ProgramType.MOVIE, 101, 9, "nl", "lijn-4.jpg", "Romance", "Comedy"),
                this.create("Het Geheim van de Vuurtoren", Program.ProgramType.MOVIE, 96, 9, "nl", "vuurtoren.jpg", "Family", "Mystery", "Adventure"),
                this.create("Operatie Stroopwafel", Program.ProgramType.MOVIE, 108, 12, "nl", "operatie-stroopwafel.jpg", "Action", "Comedy", "Crime"),
                this.create("Windkracht 12", Program.ProgramType.MOVIE, 118, 12, "nl", "windkracht-12.jpg", "Action", "Drama"),
                this.create("Red Horizon", Program.ProgramType.MOVIE, 126, 12, "en", "red-horizon.jpg", "Science Fiction", "Adventure"),
                this.create("Silent Harbor", Program.ProgramType.MOVIE, 109, 16, "en", "silent-harbor.jpg", "Crime", "Mystery"),
                this.create("Midnight Protocol", Program.ProgramType.MOVIE, 117, 16, "en", "midnight-protocol.jpg", "Action", "Thriller"),
                this.create("The Paper Dragon", Program.ProgramType.MOVIE, 94, 6, "en", "paper-dragon.jpg", "Animation", "Fantasy", "Family"),
                this.create("Last Train to Mars", Program.ProgramType.MOVIE, 121, 12, "en", "train-to-mars.jpg", "Science Fiction", "Thriller"),
                this.create("The Hollow House", Program.ProgramType.MOVIE, 102, 16, "en", "hollow-house.jpg", "Horror", "Thriller"),
                this.create("Summer in Lisbon", Program.ProgramType.MOVIE, 106, 6, "en", "summer-lisbon.jpg", "Romance", "Comedy"),
                this.create("Iron Valley", Program.ProgramType.MOVIE, 134, 16, "en", "iron-valley.jpg", "War", "Action"),
                this.create("Crown of Ashes", Program.ProgramType.MOVIE, 141, 12, "en", "crown-of-ashes.jpg", "Fantasy", "Adventure"),
                this.create("Deep Blue", Program.ProgramType.MOVIE, 88, 6, "en", "deep-blue.jpg", "Documentary", "Family"),
                this.create("The Last Ice", Program.ProgramType.MOVIE, 92, 6, "en", "last-ice.jpg", "Documentary"),
                this.create("Grandma's Heist", Program.ProgramType.MOVIE, 99, 9, "en", "grandmas-heist.jpg", "Comedy", "Crime"),
                this.create("Pixel Quest", Program.ProgramType.MOVIE, 97, 9, "en", "pixel-quest.jpg", "Animation", "Adventure"),
                this.create("Glass Memories", Program.ProgramType.MOVIE, 114, 12, "en", "glass-memories.jpg", "Drama", "Romance"),
                this.create("The Seventh Signal", Program.ProgramType.MOVIE, 119, 12, "en", "seventh-signal.jpg", "Science Fiction", "Mystery"),
                this.create("Dead End Diner", Program.ProgramType.MOVIE, 95, 16, "en", "dead-end-diner.jpg", "Horror", "Comedy"),
                this.create("Northern Lights", Program.ProgramType.MOVIE, 110, 9, "en", "northern-lights.jpg", "Adventure", "Family"),
                this.create("Double Shift", Program.ProgramType.MOVIE, 103, 12, "en", "double-shift.jpg", "Comedy", "Action"),
                this.create("Verdict", Program.ProgramType.MOVIE, 129, 12, "en", "verdict.jpg", "Crime", "Drama"),
                this.create("Echoes of Berlin", Program.ProgramType.MOVIE, 137, 16, "de", "echoes-berlin.jpg", "War", "Drama", "Mystery"),
                this.create("Le Dernier Café", Program.ProgramType.MOVIE, 100, 9, "fr", "dernier-cafe.jpg", "Romance", "Drama"),
                this.create("Neon Ronin", Program.ProgramType.MOVIE, 113, 16, "ja", "neon-ronin.jpg", "Animation", "Action", "Science Fiction"),
                this.create("El Tesoro", Program.ProgramType.MOVIE, 108, 12, "es", "el-tesoro.jpg", "Adventure", "Action"),

                // Series
                this.create("Stranger Things", Program.ProgramType.SERIES, null, 16, "en", "stranger-things.jpg", "Science Fiction", "Horror", "Drama"),
                this.create("Breaking Bad", Program.ProgramType.SERIES, null, 16, "en", "breaking-bad.jpg", "Crime", "Drama", "Thriller"),
                this.create("Brooklyn Nine-Nine", Program.ProgramType.SERIES, null, 12, "en", "brooklyn-99.jpg", "Comedy", "Crime"),
                this.create("The Witcher", Program.ProgramType.SERIES, null, 16, "en", "witcher.jpg", "Fantasy", "Action", "Adventure"),
                this.create("Undercover", Program.ProgramType.SERIES, null, 16, "nl", "undercover.jpg", "Crime", "Thriller", "Drama"),
                this.create("The Last Kingdom", Program.ProgramType.SERIES, null, 16, "en", "last-kingdom.jpg", "Action", "Drama", "War"),
                this.create("Planet Earth", Program.ProgramType.SERIES, null, 6, "en", "planet-earth.jpg", "Documentary", "Family"),
                this.create("The Office", Program.ProgramType.SERIES, null, 12, "en", "the-office.jpg", "Comedy", "Drama"),
                this.create("Dark", Program.ProgramType.SERIES, null, 16, "de", "dark.jpg", "Science Fiction", "Mystery", "Thriller"),
                this.create("Wednesday", Program.ProgramType.SERIES, null, 12, "en", "wednesday.jpg", "Fantasy", "Comedy", "Mystery"),
                this.create("Friends", Program.ProgramType.SERIES, null, 12, "en", "friends.jpg", "Comedy", "Romance"),
                this.create("Sherlock", Program.ProgramType.SERIES, null, 12, "en", "sherlock.jpg", "Crime", "Mystery", "Drama"),
                this.create("Game of Thrones", Program.ProgramType.SERIES, null, 16, "en", "game-of-thrones.jpg", "Fantasy", "Drama", "Adventure"),
                this.create("Black Mirror", Program.ProgramType.SERIES, null, 16, "en", "black-mirror.jpg", "Science Fiction", "Thriller"),
                this.create("Peaky Blinders", Program.ProgramType.SERIES, null, 16, "en", "peaky-blinders.jpg", "Crime", "Drama"),
                this.create("The Crown", Program.ProgramType.SERIES, null, 12, "en", "the-crown.jpg", "Drama"),
                this.create("Money Heist", Program.ProgramType.SERIES, null, 16, "es", "money-heist.jpg", "Crime", "Action", "Thriller"),
                this.create("Squid Game", Program.ProgramType.SERIES, null, 16, "ko", "squid-game.jpg", "Thriller", "Drama", "Action"),
                this.create("Arcane", Program.ProgramType.SERIES, null, 16, "en", "arcane.jpg", "Animation", "Fantasy", "Action"),
                this.create("Avatar: The Last Airbender", Program.ProgramType.SERIES, null, 9, "en", "avatar.jpg", "Animation", "Adventure", "Family"),
                this.create("Mocro Maffia", Program.ProgramType.SERIES, null, 16, "nl", "mocro-maffia.jpg", "Crime", "Thriller"),
                this.create("Penoza", Program.ProgramType.SERIES, null, 16, "nl", "penoza.jpg", "Crime", "Drama"),
                this.create("Flikken Maastricht", Program.ProgramType.SERIES, null, 12, "nl", "flikken-maastricht.jpg", "Crime", "Action"),
                this.create("De Dijkwachters", Program.ProgramType.SERIES, null, 12, "nl", "dijkwachters.jpg", "Drama", "Action"),
                this.create("Kantine 3B", Program.ProgramType.SERIES, null, 9, "nl", "kantine-3b.jpg", "Comedy"),
                this.create("Het Spookhotel", Program.ProgramType.SERIES, null, 9, "nl", "spookhotel.jpg", "Family", "Mystery", "Fantasy"),
                this.create("Orbit", Program.ProgramType.SERIES, null, 12, "en", "orbit.jpg", "Science Fiction", "Drama"),
                this.create("Cold Case Harbor", Program.ProgramType.SERIES, null, 16, "en", "cold-case-harbor.jpg", "Crime", "Mystery"),
                this.create("The Night Shift Club", Program.ProgramType.SERIES, null, 12, "en", "night-shift-club.jpg", "Comedy", "Drama"),
                this.create("Kingdom of Salt", Program.ProgramType.SERIES, null, 16, "en", "kingdom-of-salt.jpg", "Fantasy", "War", "Adventure"),
                this.create("Robo Rangers", Program.ProgramType.SERIES, null, 6, "en", "robo-rangers.jpg", "Animation", "Family", "Science Fiction"),
                this.create("Wild Europe", Program.ProgramType.SERIES, null, 6, "en", "wild-europe.jpg", "Documentary", "Family"),
                this.create("True Crime Files", Program.ProgramType.SERIES, null, 16, "en", "true-crime-files.jpg", "Documentary", "Crime"),
                this.create("Hearts on Call", Program.ProgramType.SERIES, null, 12, "en", "hearts-on-call.jpg", "Romance", "Drama"),
                this.create("Graveyard Shift", Program.ProgramType.SERIES, null, 16, "en", "graveyard-shift.jpg", "Horror", "Comedy"),
                this.create("The Cartographer", Program.ProgramType.SERIES, null, 12, "en", "cartographer.jpg", "Adventure", "Mystery"),
                this.create("Frontline 1944", Program.ProgramType.SERIES, null, 16, "en", "frontline-1944.jpg", "War", "Drama", "Documentary"),
                this.create("Tokyo Drifters", Program.ProgramType.SERIES, null, 12, "ja", "tokyo-drifters.jpg", "Animation", "Action"),
                this.create("Les Voisins", Program.ProgramType.SERIES, null, 12, "fr", "les-voisins.jpg", "Comedy", "Mystery"),
                this.create("Signal Lost", Program.ProgramType.SERIES, null, 16, "de", "signal-lost.jpg", "Thriller", "Science Fiction")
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