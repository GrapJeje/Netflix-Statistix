package nl.jasonvanloon.netflixstatistix.controllers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nl.jasonvanloon.netflixstatistix.models.Account;
import nl.jasonvanloon.netflixstatistix.models.Profile;
import nl.jasonvanloon.netflixstatistix.repositories.ProfileRepository;
import nl.jasonvanloon.netflixstatistix.services.CookieService;
import nl.jasonvanloon.netflixstatistix.services.SessionService;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.Duration;

@Controller
@RequiredArgsConstructor
public class ProfileController {
    final ProfileRepository profileRepository;
    final SessionService sessionService;

    @GetMapping("/profiles")
    public String index(Model model, HttpServletRequest request, HttpServletResponse response) {
        Account account = this.getAccount(request);
        if (account == null) return "redirect:/login";

        // Remove the selected profile
        CookieService.removeCookie(request, response, "selected_profile");

        model.addAttribute("account", account);
        model.addAttribute("profiles", profileRepository.getProfilesByAccount(account));

        return "profiles/index";
    }

    @GetMapping("/profile/create")
    public String showCreate(Model model, HttpServletRequest request) {
        if (this.getAccount(request) == null) return "redirect:/login";

        model.addAttribute("profile", new Profile());

        return "profiles/create";
    }

    @GetMapping("/profile/edit")
    public String showEdit(@RequestParam Long profileId, Model model, HttpServletRequest request) {
        Account account = this.getAccount(request);
        if (account == null) return "redirect:/login";

        // Check if the profile belongs to the account
        Profile profile = profileRepository.findByIdAndAccount(profileId, account).orElse(null);
        if (profile == null) return "redirect:/profiles";

        model.addAttribute("profile", profile);
        model.addAttribute("profileId", profileId);

        return "profiles/edit";
    }

    @GetMapping("/profile/menu")
    public String menu(Model model, HttpServletRequest request, HttpServletResponse response) {
        // Loaded through HTMX, so redirect with a header
        Account account = this.getAccount(request);
        if (account == null) {
            response.setHeader("HX-Redirect", "/login");
            return null;
        }

        model.addAttribute("profiles", profileRepository.getProfilesByAccount(account));

        return "fragments/profile-menu :: menu";
    }

    @PostMapping("/profile/create")
    public String create(@Valid @ModelAttribute Profile profile, BindingResult bindingResult, HttpServletRequest request,
                         HttpServletResponse response) {
        Account account = this.getAccount(request);
        if (account == null) {
            response.setHeader("HX-Redirect", "/login");
            return null;
        }

        // Check for validation errors
        if (bindingResult.hasErrors()) {
            return "profiles/create";
        }

        // Create a new profile
        profile.setId(null);
        profile.setAccount(account);
        profileRepository.save(profile);

        response.setHeader("HX-Redirect", "/profiles");
        return null;
    }

    @PostMapping("/profile/edit")
    public String edit(@RequestParam Long profileId, @Valid @ModelAttribute Profile updatedProfile, BindingResult bindingResult,
                       HttpServletRequest request, HttpServletResponse response, Model model) {
        Account account = this.getAccount(request);
        if (account == null) {
            response.setHeader("HX-Redirect", "/login");
            return null;
        }

        // Check if the profile belongs to the account
        Profile profile = profileRepository.findByIdAndAccount(profileId, account).orElse(null);

        if (profile == null) {
            response.setHeader("HX-Redirect", "/profiles");
            return null;
        }

        // Check for validation errors
        if (bindingResult.hasErrors()) {
            model.addAttribute("profileId", profileId);
            return "profiles/edit";
        }

        // Update the profile
        profile.setName(updatedProfile.getName());
        profile.setBirthYear(updatedProfile.getBirthYear());
        profileRepository.save(profile);

        response.setHeader("HX-Redirect", "/profiles");
        return null;
    }

    @PostMapping("/profile/delete")
    public void delete(@RequestParam Long profileId, HttpServletRequest request, HttpServletResponse response) {
        Account account = this.getAccount(request);
        if (account == null) {
            response.setHeader("HX-Redirect", "/login");
            return;
        }

        // Check if the profile belongs to the account
        Profile profile = profileRepository.findByIdAndAccount(profileId, account).orElse(null);

        if (profile == null) {
            response.setHeader("HX-Redirect", "/profiles");
            return;
        }

        // Remove the selected profile cookie
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (!cookie.getName().equals("selected_profile")) continue;
                if (!cookie.getValue().equals(profileId.toString())) continue;

                Cookie selectedProfileCookie = new Cookie("selected_profile", "");
                selectedProfileCookie.setPath("/");
                selectedProfileCookie.setHttpOnly(true);
                selectedProfileCookie.setMaxAge(0);

                response.addCookie(selectedProfileCookie);
            }
        }

        // Delete the profile
        profileRepository.delete(profile);

        response.setHeader("HX-Redirect", "/profiles");
    }

    @PostMapping("/profile/select")
    public void selectProfile(@RequestParam Long profileId, HttpServletRequest request, HttpServletResponse response) {
        Account account = this.getAccount(request);
        if (account == null) {
            response.setHeader("HX-Redirect", "/login");
            return;
        }

        // Check if the profile belongs to the account
        if (!profileRepository.existsByIdAndAccount(profileId, account)) {
            response.setHeader("HX-Redirect", "/profiles");
            return;
        }

        // Create a new cookie
        Cookie cookie = new Cookie("selected_profile", profileId.toString());
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge((int) Duration.ofDays(30).getSeconds());

        response.addCookie(cookie);
        response.setHeader("HX-Redirect", "/");
    }

    @Nullable
    Account getAccount(HttpServletRequest request) {
        String token = sessionService.getTokenFromCookies(request);

        if (token == null) return null;

        Account account = sessionService.getAccountFromSession(token);

        // If the account does not exist, invalidate the session
        if (account == null) {
            sessionService.invalidateSession(token);
            return null;
        }

        return account;
    }
}