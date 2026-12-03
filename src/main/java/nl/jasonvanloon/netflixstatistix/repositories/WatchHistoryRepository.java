package nl.jasonvanloon.netflixstatistix.repositories;

import nl.jasonvanloon.netflixstatistix.models.WatchHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WatchHistoryRepository extends JpaRepository<WatchHistory, Long> {
}
