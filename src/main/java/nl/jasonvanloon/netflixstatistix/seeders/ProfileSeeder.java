package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.repositories.AccountRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProfileRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ProfileSeeder extends Seeder {
    final ProfileRepository profileRepository;
    final AccountRepository accountRepository;

    @Override
    public void run() {
        if (profileRepository.count() > 0) return;

        List<Profile> profiles = new ArrayList<>();

        this.addProfiles(profiles, "John Smith",
                new String[]{"John", "Sarah", "Mike"},
                new Integer[]{1998, 2000, 2012});

        this.addProfiles(profiles, "Emma Johnson",
                new String[]{"Emma", "Oliver"},
                new Integer[]{1995, 2015});

        this.addProfiles(profiles, "Lucas de Vries",
                new String[]{"Lucas", "Lisa", "Max"},
                new Integer[]{2004, 2003, 2010});

        this.addProfiles(profiles, "Sophie Williams",
                new String[]{"Sophie", "James"},
                new Integer[]{1999, 1997});

        this.addProfiles(profiles, "Oliver Brown",
                new String[]{"Oliver", "Charlotte", "Henry"},
                new Integer[]{1990, 1992, 2016});

        profileRepository.saveAll(profiles);

        log.info("Seeded {} profiles.", profiles.size());
    }

    void addProfiles(List<Profile> profiles, String accountName,
                             String[] names, Integer[] birthYears) {
        Account account = accountRepository.findAll().stream()
                .filter(a -> a.getName().equals(accountName))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Account not found: " + accountName));

        for (int i = 0; i < names.length; i++) {
            Profile profile = new Profile();

            profile.setName(names[i]);
            profile.setBirthYear(birthYears[i]);
            profile.setAccount(account);

            profiles.add(profile);
        }
    }
}