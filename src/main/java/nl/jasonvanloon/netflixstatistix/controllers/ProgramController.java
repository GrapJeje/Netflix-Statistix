package nl.jasonvanloon.netflixstatistix.controllers;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Genre;
import nl.jasonvanloon.netflixstatistix.models.Program;
import nl.jasonvanloon.netflixstatistix.repositories.ProgramRepository;
import nl.jasonvanloon.netflixstatistix.services.AccountService;
import nl.jasonvanloon.netflixstatistix.services.SuggestedProgramsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class ProgramController {
    final ProgramRepository programRepository;
    final SuggestedProgramsService suggestedProgramsService;
    final AccountService accountService;

    @GetMapping("/")
    public String index(@RequestParam(required = false) Long genreId,
                        @RequestParam(required = false) Program.ProgramType type,
                        Model model,
                        HttpServletRequest request) {
        // Get the programs grouped by genre, keeping the query order
        Map<Genre, List<Program>> grouped = programRepository.findAllGroupedByGenre()
                .stream()
                .collect(Collectors.groupingBy(
                        row -> (Genre) row[0],
                        LinkedHashMap::new,
                        Collectors.mapping(row -> (Program) row[1], Collectors.toList())
                ));

        // Apply the genre and type filters
        Map<Genre, List<Program>> programs = new LinkedHashMap<>();
        grouped.forEach((genre, list) -> {
            if (genreId != null && !genre.getId().equals(genreId)) {
                return;
            }

            List<Program> filtered = list.stream()
                    .filter(program -> type == null || program.getType() == type)
                    .toList();

            if (!filtered.isEmpty()) {
                programs.put(genre, filtered);
            }
        });

        // Recommendations are hidden when filtering on genre, and follow the type filter
        List<Program> suggestedPrograms = List.of();
        if (genreId == null) {
            suggestedPrograms = suggestedProgramsService.getSuggestedPrograms(accountService.getProfile(request))
                    .stream()
                    .filter(program -> type == null || program.getType() == type)
                    .toList();
        }

        model.addAttribute("genres", List.copyOf(grouped.keySet()));
        model.addAttribute("programs", programs);
        model.addAttribute("suggestedPrograms", suggestedPrograms);
        model.addAttribute("selectedGenre", genreId);
        model.addAttribute("selectedType", type == null ? "" : type.name());
        return "index";
    }

    @GetMapping("/program/{id}")
    public String program(@PathVariable Long id, Model model) {
        // TODO: MAKE CONTROLLER
        return "index";
    }
}