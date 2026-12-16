package nl.jasonvanloon.netflixstatistix.repositories;

import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.models.WatchHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WatchHistoryRepository extends JpaRepository<WatchHistory, Long> {
    List<WatchHistory> findAllByProfileAndWatchPercentageGreaterThan(Profile profile, Double watchPercentage);

    boolean existsByProfileAndProgram(Profile profile, Program program);
}
