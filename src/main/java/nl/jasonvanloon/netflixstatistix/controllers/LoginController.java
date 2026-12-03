package nl.jasonvanloon.netflixstatistix.controllers;

import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.repositories.AccountRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class LoginController {
    final AccountRepository repository;

    @GetMapping("/login")
    public String index(Model model) {
        model.addAttribute("account", repository.findAll());

        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam Integer accountId, Model model) {


        return "redirect:/";
    }
}
