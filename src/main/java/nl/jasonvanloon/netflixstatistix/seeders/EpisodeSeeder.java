package nl.jasonvanloon.netflixstatistix.seeders;

import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Episode;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.repositories.EpisodeRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.seeders.utils.Seeder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EpisodeSeeder extends Seeder {
    final EpisodeRepository episodeRepository;
    final ProgramRepository programRepository;

    @Override
    public void run() {
        if (episodeRepository.count() > 0) return;

        List<Episode> episodes = new ArrayList<>();

        this.addEpisodes(episodes, "Stranger Things",
                "The Vanishing", "The Other Side", "The Upside Down", "The Final Experiment");

        this.addEpisodes(episodes, "Breaking Bad",
                "Pilot", "Cat's in the Bag", "And the Bag's in the River", "Cancer Man");

        this.addEpisodes(episodes, "Brooklyn Nine-Nine",
                "Pilot", "The Tagger", "The Slump", "M.E. Time");

        this.addEpisodes(episodes, "The Witcher",
                "The End's Beginning", "Four Marks", "Betrayer Moon", "Of Banquets, Bastards and Burials");

        this.addEpisodes(episodes, "Undercover",
                "De Ontmoeting", "De Operatie", "Vertrouwen", "De Afrekening");

        this.addEpisodes(episodes, "The Last Kingdom",
                "The Last Kingdom", "Episode Two", "Episode Three", "Episode Four");

        this.addEpisodes(episodes, "Planet Earth",
                "From Pole to Pole", "Mountains", "Fresh Water", "Caves");

        this.addEpisodes(episodes, "The Office",
                "Pilot", "Diversity Day", "Health Care", "The Alliance");

        this.addEpisodes(episodes, "Dark",
                "Secrets", "Lies", "Past and Present", "Double Lives");

        this.addEpisodes(episodes, "Wednesday",
                "Wednesday's Child Is Full of Woe", "Woe Is the Loneliest Number",
                "Friend or Woe", "Woe What a Night");

        this.addEpisodes(episodes, "Friends",
                "The Pilot", "The One with the Sonogram at the End",
                "The One with the Thumb", "The One with George Stephanopoulos");

        this.addEpisodes(episodes, "Sherlock",
                "A Study in Pink", "The Blind Banker", "The Great Game", "A Scandal in Belgravia");

        this.addEpisodes(episodes, "Game of Thrones",
                "Winter Is Coming", "The Kingsroad", "Lord Snow", "Cripples, Bastards, and Broken Things");

        this.addEpisodes(episodes, "Black Mirror",
                "The National Anthem", "Fifteen Million Merits", "The Entire History of You", "Be Right Back");

        this.addEpisodes(episodes, "Peaky Blinders",
                "Episode One", "Episode Two", "Episode Three", "Episode Four");

        this.addEpisodes(episodes, "The Crown",
                "Wolferton Splash", "Hyde Park Corner", "Windsor", "Act of God");

        this.addEpisodes(episodes, "Money Heist",
                "Episode One", "Episode Two", "Episode Three", "Episode Four");

        this.addEpisodes(episodes, "Squid Game",
                "Red Light, Green Light", "Hell", "The Man with the Umbrella", "Stick to the Team");

        this.addEpisodes(episodes, "Arcane",
                "Welcome to the Playground", "Some Mysteries Are Better Left Unsolved",
                "The Base Violence Necessary for Change", "Happy Progress Day!");

        this.addEpisodes(episodes, "Avatar: The Last Airbender",
                "The Boy in the Iceberg", "The Avatar Returns",
                "The Southern Air Temple", "The Warriors of Kyoshi");

        this.addEpisodes(episodes, "Mocro Maffia",
                "Aflevering 1", "Aflevering 2", "Aflevering 3", "Aflevering 4");

        this.addEpisodes(episodes, "Penoza",
                "Aflevering 1", "Aflevering 2", "Aflevering 3", "Aflevering 4");

        this.addEpisodes(episodes, "Flikken Maastricht",
                "Aflevering 1", "Aflevering 2", "Aflevering 3", "Aflevering 4");

        this.addEpisodes(episodes, "De Dijkwachters",
                "Hoogwater", "De Breuk", "Zandzakken", "Stormvloed");

        this.addEpisodes(episodes, "Kantine 3B",
                "De Eerste Pauze", "Frikandellenoorlog", "Nablijven", "Het Schoolfeest");

        this.addEpisodes(episodes, "Het Spookhotel",
                "Kamer 13", "De Verdwenen Sleutel", "Gefluister op Zolder", "De Laatste Gast");

        this.addEpisodes(episodes, "Orbit",
                "Liftoff", "Silent Station", "Debris", "Reentry");

        this.addEpisodes(episodes, "Cold Case Harbor",
                "Low Tide", "The Missing Skipper", "Pier Nine", "Dead Water");

        this.addEpisodes(episodes, "The Night Shift Club",
                "Clocking In", "Vending Machine Blues", "3 A.M.", "Morning Handover");

        this.addEpisodes(episodes, "Kingdom of Salt",
                "The White Coast", "A Broken Oath", "The Siege", "Salt and Iron");

        this.addEpisodes(episodes, "Robo Rangers",
                "Power On", "Low Battery", "The Scrap Monster", "Team Upgrade");

        this.addEpisodes(episodes, "Wild Europe",
                "The Alps", "Northern Forests", "Great Rivers", "Mediterranean Shores");

        this.addEpisodes(episodes, "True Crime Files",
                "The Vanished Heir", "The Forger", "The Night Train", "The Last Witness");

        this.addEpisodes(episodes, "Hearts on Call",
                "First Shift", "Double Booked", "Code Blue", "Off Duty");

        this.addEpisodes(episodes, "Graveyard Shift",
                "New Hire", "Restless Residents", "Full Moon", "Overtime");

        this.addEpisodes(episodes, "The Cartographer",
                "The Blank Map", "North by Nowhere", "The Hidden Pass", "Here Be Dragons");

        this.addEpisodes(episodes, "Frontline 1944",
                "The Landing", "Across the River", "Winter Line", "Liberation");

        this.addEpisodes(episodes, "Tokyo Drifters",
                "Night Race", "The Rival", "Rain Run", "Final Corner");

        this.addEpisodes(episodes, "Les Voisins",
                "The New Neighbour", "Thin Walls", "The Spare Key", "The Block Party");

        this.addEpisodes(episodes, "Signal Lost",
                "Static", "The Frequency", "Blackout", "Contact");

        episodeRepository.saveAll(episodes);

        log.info("Seeded {} episodes.", episodes.size());
    }

    void addEpisodes(List<Episode> episodes, String programName, String... names) {
        Program program = programRepository.findAll().stream()
                .filter(p -> p.getName().equals(programName))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Program not found: " + programName));

        int index = 1;

        for (String name : names) {
            Episode episode = new Episode();

            episode.setProgram(program);
            episode.setName("S01E" + String.format("%02d", index++) + " - " + name);
            episode.setDuration(35L + (index * 3L));

            episodes.add(episode);
        }
    }
}