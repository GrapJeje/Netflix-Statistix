package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.repositories.AccountRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AccountSeeder extends Seeder {
    final AccountRepository accountRepository;

    @Override
    public void run() {
        if (accountRepository.count() > 0) return;

        List<Account> accounts = List.of(
                this.create("John Smith", "Main Street 12, Amsterdam"),
                this.create("Emma Johnson", "Baker Street 221, London"),
                this.create("Lucas de Vries", "Kerkstraat 45, Utrecht"),
                this.create("Sophie Williams", "Oxford Street 18, Rotterdam"),
                this.create("Oliver Brown", "Parklaan 7, Eindhoven")
        );

        accountRepository.saveAll(accounts);

        log.info("Seeded {} accounts.", accounts.size());
    }

    Account create(String name, String address) {
        Account account = new Account();

        account.setName(name);
        account.setAddress(address);

        return account;
    }
}