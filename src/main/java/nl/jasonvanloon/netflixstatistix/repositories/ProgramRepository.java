package nl.jasonvanloon.netflixstatistix.repositories;

import nl.jasonvanloon.netflixstatistix.models.Genre;
import nl.jasonvanloon.netflixstatistix.models.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {
    @Query("""
            SELECT DISTINCT g, p
            FROM Program p
            JOIN p.genres g
            ORDER BY g.name, p.name
            """)
    List<Object[]> findAllGroupedByGenre();

    @Query("""
        SELECT p
        FROM Program p
        JOIN p.genres g
        WHERE g = :genre
        ORDER BY p.name
        """)
    List<Program> findAllByGenre(Genre genre);
}
