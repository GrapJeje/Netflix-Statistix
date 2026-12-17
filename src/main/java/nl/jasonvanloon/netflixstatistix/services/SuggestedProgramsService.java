package nl.jasonvanloon.netflixstatistix.services;

import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Genre;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.models.WatchHistory;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.repositories.WatchHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SuggestedProgramsService {
    final WatchHistoryRepository watchHistoryRepository;
    final ProgramRepository programRepository;

    /**
     * Returns suggested programs for a profile, ordered from highest to lowest score.
     *
     * <p><b>1. Genre average</b><br>
     * Only watch history entries with a watch percentage above 50 are used.
     * For each genre, the average is the sum of those percentages divided by the
     * number of entries. Genres are processed from highest to lowest average.
     *
     * <p><b>2. Program score</b><br>
     * For each genre, every program in it that has no watch history for this profile
     * (at any percentage) is scored. With {@code avg} as the genre average and
     * {@code n} as the number of genres of the program:
     * <ul>
     *   <li>The score starts at 0. If the program was already added through an
     *       earlier genre, it starts at that previous score plus a bonus of 30.</li>
     *   <li>If {@code n > 1}: subtract 25 when {@code avg < 85}, then add
     *       {@code round((avg + 10) / n)}.</li>
     *   <li>Otherwise: add {@code round(avg)}.</li>
     *   <li>The result is clamped between 1 and 100.</li>
     * </ul>
     *
     * <p><b>Example</b><br>
     * A program with two genres, with averages 90 and 70. The first genre gives
     * {@code round((90 + 10) / 2) = 50}. The second genre gives
     * {@code 50 + 30 - 25 + round((70 + 10) / 2) = 95}.
     *
     * @param profile the profile to suggest programs for
     * @return at most 25 unwatched programs from the watched genres, sorted by score
     *         (descending); empty when no watch history qualifies
     */
    public List<Program> getSuggestedPrograms(Profile profile) {
        // Get the watchHistory of this profile, the program needs to be watched for a minimum of 50%
        List<WatchHistory> watchHistory = watchHistoryRepository
                .findAllByProfileAndWatchPercentageGreaterThan(profile, 50.0);

        // Get all the genres of the watched programs
        Map<Genre, List<WatchHistory>> genres = watchHistory.stream()
                .filter(history -> history.getProgram() != null)
                .flatMap(history -> history.getProgram().getGenres().stream()
                        .map(genre -> Map.entry(genre, history)))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));

        List<SuggestedGenre> suggestedGenres = new ArrayList<>();

        // Loop through all genres and sum the average of the percentages
        for (Map.Entry<Genre, List<WatchHistory>> entry : genres.entrySet()) {
            Genre genre = entry.getKey();
            List<WatchHistory> watchHistories = entry.getValue();

            // Calculate the total percentage
            double totalPercentage = watchHistories.stream()
                    .mapToDouble(WatchHistory::getWatchPercentage)
                    .sum();

            // Create a new suggested genre
            SuggestedGenre suggestedGenre = new SuggestedGenre(genre, totalPercentage, watchHistories.size());
            suggestedGenres.add(suggestedGenre);
        }

        // Sort genres by their average watch percentage
        suggestedGenres.sort((a, b) -> Double.compare(b.getPercentage(), a.getPercentage()));

        List<SuggestedProgram> suggestedPrograms = new ArrayList<>();

        // Get programs for each genre
        for (SuggestedGenre suggestedGenre : suggestedGenres) {
            Genre genre = suggestedGenre.genre();

            // Get all programs of this genre
            List<Program> programs = programRepository.findAllByGenre(genre);

            for (Program program : programs) {
                // Check if already watched
                if (watchHistoryRepository.existsByProfileAndProgram(profile, program)) continue;

                int score = 0;
                SuggestedProgram suggestedProgram = null;

                // Check if the program is already inside the list
                for (SuggestedProgram sp : suggestedPrograms) {
                    if (sp.program().equals(program)) {
                        suggestedProgram = sp;
                        score = sp.score();
                        score += 30; // Add an extra score of 30 when already in the suggestedList
                        break;
                    }
                }

                List<Genre> programGenres = program.getGenres();
                int genreCount = programGenres.size();

                if (genreCount > 1) {
                    double percentageWatched = suggestedGenre.getPercentage();

                    // If the genre percentage has not been watched too much, add a negative score
                    // The user will probably not like this program
                    if (percentageWatched < 85) score -= 25;

                    // If the program has more genres, divide the score added
                    score += (int) Math.round((percentageWatched + 10) / genreCount);
                } else
                    // If this is the only genre, just add the percentage to the score
                    score += (int) Math.round(suggestedGenre.getPercentage());

                // Validate the scores
                if (score > 100) score = 100;
                if (score < 1) score = 1;

                // Remove the old score
                if (suggestedProgram != null) suggestedPrograms.remove(suggestedProgram);

                // Add the program to cache
                suggestedPrograms.add(new SuggestedProgram(program, score));
            }

            // Sort from high to low
            suggestedPrograms.sort((a, b) -> Integer.compare(b.score(), a.score()));
        }

        // Return the highest scoring programs
        return suggestedPrograms.stream()
                .limit(25)
                .map(SuggestedProgram::program)
                .toList();
    }

    record SuggestedGenre(Genre genre, double totalPercentage, int amount) {
        public double getPercentage() {
            return totalPercentage / amount;
        }
    }

    /// Score is a minimum of 0 and a maximum of 100
    record SuggestedProgram(Program program, int score) {}
}