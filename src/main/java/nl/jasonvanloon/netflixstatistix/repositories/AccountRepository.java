package nl.jasonvanloon.netflixstatistix.repositories;

import nl.jasonvanloon.netflixstatistix.models.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
}
