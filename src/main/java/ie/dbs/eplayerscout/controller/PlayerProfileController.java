
package ie.dbs.eplayerscout.controller;

import ie.dbs.eplayerscout.model.PlayerProfile;
import ie.dbs.eplayerscout.service.PlayerProfileService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import ie.dbs.eplayerscout.service.ScoutEvaluationService;
import org.springframework.web.bind.WebDataBinder;
@Controller
@RequestMapping("/players")
public class PlayerProfileController {

    private final PlayerProfileService service;
    private final ScoutEvaluationService evaluationService;

    public PlayerProfileController(
            PlayerProfileService service,
            ScoutEvaluationService evaluationService) {

        this.service = service;
        this.evaluationService = evaluationService;
    }// Restrict which fields can be submitted through the form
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
    // Display all players
    @GetMapping
    public String listPlayers(Model model) {
        model.addAttribute("players", service.findAll());
        return "players/list";
    }

    // Display the registration form
    @GetMapping("/new")
    public String newPlayer(Model model) {
        model.addAttribute("player", new PlayerProfile());
        return "players/new";
    }

    // Save a new player
    @PostMapping
    public String savePlayer(
            @Valid @ModelAttribute("player") PlayerProfile player,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "players/new";
        }

        player.setId(null);
        player.setUser(null);

        service.save(player);

        return "redirect:/players";
    }

    // Display the edit form
    @GetMapping("/{id}/edit")
    public String editPlayer(@PathVariable Long id, Model model) {
        model.addAttribute("player", service.findById(id));
        return "players/edit";
    }

    // Update an existing player
    @PostMapping("/{id}/edit")
    public String updatePlayer(
            @PathVariable Long id,
            @Valid @ModelAttribute("player") PlayerProfile player,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            player.setId(id);
            return "players/edit";
        }

        PlayerProfile existingPlayer = service.findById(id);

        existingPlayer.setNickname(player.getNickname());
        existingPlayer.setRealName(player.getRealName());
        existingPlayer.setPlatform(player.getPlatform());
        existingPlayer.setFavouriteGame(player.getFavouriteGame());
        existingPlayer.setWins(player.getWins());
        existingPlayer.setLosses(player.getLosses());

        service.save(existingPlayer);

        return "redirect:/players";
    }

    // Delete a player
    @PostMapping("/{id}/delete")
    public String deletePlayer(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/players";
    }
    // Display player statistics
    @GetMapping("/statistics/{id}")
    public String showStatistics(@PathVariable Long id, Model model) {

        PlayerProfile player = service.findById(id);

        model.addAttribute("player", player);

        model.addAttribute("totalMatches",
                service.calculateTotalMatches(player));

        model.addAttribute("winRate",
                service.calculateWinRate(player));

        model.addAttribute("averageTechnicalSkill",
                evaluationService.calculateAverageTechnicalSkill(id));

        model.addAttribute("averageTeamwork",
                evaluationService.calculateAverageTeamwork(id));

        model.addAttribute("averageCommunication",
                evaluationService.calculateAverageCommunication(id));

        model.addAttribute("overallRating",
                evaluationService.calculateOverallRating(id));

        model.addAttribute("totalEvaluations",
                evaluationService.findByPlayerId(id).size());

        return "players/statistics";
    }
}
