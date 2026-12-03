package nl.jasonvanloon.netflixstatistix.repositories;

import nl.jasonvanloon.netflixstatistix.models.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {
}
