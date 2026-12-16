package nl.jasonvanloon.netflixstatistix.controllers;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Genre;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.repositories.ProfileRepository;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.services.AccountService;
import nl.jasonvanloon.netflixstatistix.services.SuggestedProgramsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class ProgramController {
    final ProfileRepository profileRepository;
    final ProgramRepository programRepository;
    final SuggestedProgramsService suggestedProgramsService;
    final AccountService accountService;

    @GetMapping("/")
    public String index(Model model, HttpServletRequest request) {
        // Get the programs grouped by genre
        Map<Genre, List<Program>> programs = programRepository.findAllGroupedByGenre()
                .stream()
                .collect(Collectors.groupingBy(
                        row -> (Genre) row[0],
                        Collectors.mapping(row -> (Program) row[1], Collectors.toList())
                ));

        List<Program> suggestedPrograms = suggestedProgramsService.getSuggestedPrograms(accountService.getProfile(request));

        model.addAttribute("programs", programs);
        return "index";
    }
}