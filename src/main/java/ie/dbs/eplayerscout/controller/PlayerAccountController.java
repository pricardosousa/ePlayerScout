package ie.dbs.eplayerscout.controller;

import ie.dbs.eplayerscout.model.AppUser;
import ie.dbs.eplayerscout.model.PlayerProfile;
import ie.dbs.eplayerscout.repository.AppUserRepository;
import ie.dbs.eplayerscout.service.PlayerProfileService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import ie.dbs.eplayerscout.service.ScoutEvaluationService;
@Controller
@RequestMapping("/my-profile")
public class PlayerAccountController {

    private final PlayerProfileService playerService;
    private final AppUserRepository userRepository;
    private final ScoutEvaluationService evaluationService;

    public PlayerAccountController(
            PlayerProfileService playerService,
            AppUserRepository userRepository,
            ScoutEvaluationService evaluationService) {

        this.playerService = playerService;
        this.userRepository = userRepository;
        this.evaluationService = evaluationService;
    }

    // Get the currently authenticated player account
    private AppUser getCurrentUser(Authentication authentication) {

        AppUser user = userRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new AccessDeniedException("User not found"));

        if (!"PLAYER".equals(user.getRole())) {
            throw new AccessDeniedException("Access denied");
        }

        return user;
    }

    // Display the player's own profile
    @GetMapping
    public String myProfile(Authentication authentication,
                            Model model) {

        AppUser user = getCurrentUser(authentication);

        Optional<PlayerProfile> profile =
                playerService.findByUserId(user.getId());

        model.addAttribute("user", user);

        if (profile.isPresent()) {
            model.addAttribute("player", profile.get());
            return "my-profile/view";
        }

        model.addAttribute("player", new PlayerProfile());

        return "my-profile/new";
    }
    // Restrict which fields can be submitted by the player
    @InitBinder("player")
    public void configureBinding(WebDataBinder binder) {
        binder.setAllowedFields(
                "nickname",
                "realName",
                "platform",
                "favouriteGame",
                "wins",
                "losses"
        );
    }
    // Create the player's own profile
    @PostMapping("/save")
    public String saveProfile(
            @Valid @ModelAttribute("player") PlayerProfile player,
            BindingResult bindingResult,
            Authentication authentication,
            Model model) {

        AppUser user = getCurrentUser(authentication);

        if (playerService.existsByUserId(user.getId())) {
            return "redirect:/my-profile";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("user", user);
            return "my-profile/new";
        }

        player.setId(null);
        player.setUser(user);

        playerService.save(player);

        return "redirect:/my-profile";
    }

    // Display the player's own edit form
    @GetMapping("/edit")
    public String editProfile(Authentication authentication,
                              Model model) {

        AppUser user = getCurrentUser(authentication);

        Optional<PlayerProfile> profile =
                playerService.findByUserId(user.getId());

        if (profile.isEmpty()) {
            return "redirect:/my-profile";
        }

        model.addAttribute("player", profile.get());

        return "my-profile/edit";
    }

    // Update the player's own profile
    @PostMapping("/update")
    public String updateProfile(
            @Valid @ModelAttribute("player") PlayerProfile player,
            BindingResult bindingResult,
            Authentication authentication) {

        AppUser user = getCurrentUser(authentication);

        Optional<PlayerProfile> profile =
                playerService.findByUserId(user.getId());

        if (profile.isEmpty()) {
            return "redirect:/my-profile";
        }

        if (bindingResult.hasErrors()) {
            return "my-profile/edit";
        }

        PlayerProfile existingPlayer = profile.get();

        existingPlayer.setNickname(player.getNickname());
        existingPlayer.setRealName(player.getRealName());
        existingPlayer.setPlatform(player.getPlatform());
        existingPlayer.setFavouriteGame(player.getFavouriteGame());
        existingPlayer.setWins(player.getWins());
        existingPlayer.setLosses(player.getLosses());

        playerService.save(existingPlayer);

        return "redirect:/my-profile";
    }
    // Display evaluations received by the authenticated player
    @GetMapping("/evaluations")
    public String myEvaluations(Authentication authentication,
                                Model model) {

        AppUser user = getCurrentUser(authentication);

        Optional<PlayerProfile> profile =
                playerService.findByUserId(user.getId());

        if (profile.isEmpty()) {
            return "redirect:/my-profile";
        }

        PlayerProfile player = profile.get();

        model.addAttribute("player", player);

        model.addAttribute("evaluations",
                evaluationService.findByPlayerId(player.getId()));

        return "my-profile/evaluations";
    }
}