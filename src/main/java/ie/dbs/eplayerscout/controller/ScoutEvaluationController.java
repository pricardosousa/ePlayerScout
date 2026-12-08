package ie.dbs.eplayerscout.controller;

import ie.dbs.eplayerscout.model.PlayerProfile;
import ie.dbs.eplayerscout.model.ScoutEvaluation;
import ie.dbs.eplayerscout.service.PlayerProfileService;
import ie.dbs.eplayerscout.service.ScoutEvaluationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/evaluations")
public class ScoutEvaluationController {

    private final ScoutEvaluationService evaluationService;
    private final PlayerProfileService playerService;

    public ScoutEvaluationController(
            ScoutEvaluationService evaluationService,
            PlayerProfileService playerService) {

        this.evaluationService = evaluationService;
        this.playerService = playerService;
    }

    // List evaluations for a specific player
    @GetMapping("/player/{playerId}")
    public String listEvaluations(
            @PathVariable Long playerId, Model model) {

        PlayerProfile player = playerService.findById(playerId);

        model.addAttribute("player", player);
        model.addAttribute("evaluations",
                evaluationService.findByPlayerId(playerId));

        return "evaluations/list";
    }

    // Display the new evaluation form
    @GetMapping("/new/{playerId}")
    public String newEvaluation(
            @PathVariable Long playerId, Model model) {

        PlayerProfile player = playerService.findById(playerId);

        model.addAttribute("player", player);
        model.addAttribute("evaluation", new ScoutEvaluation());

        return "evaluations/new";
    }


    // Save a new evaluation
    @PostMapping("/save/{playerId}")
    public String saveEvaluation(
            @PathVariable Long playerId,
            @Valid @ModelAttribute("evaluation") ScoutEvaluation evaluation,
            BindingResult bindingResult,
            Model model) {

        PlayerProfile player = playerService.findById(playerId);

        // Check validation errors
        if (bindingResult.hasErrors()) {
            model.addAttribute("player", player);
            return "evaluations/new";
        }

        evaluation.setId(null);
        evaluation.setPlayer(player);
        evaluationService.save(evaluation);

        return "redirect:/evaluations/player/" + playerId;
    }
    // Display the edit evaluation form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        ScoutEvaluation evaluation = evaluationService.findById(id);

        model.addAttribute("evaluation", evaluation);
        model.addAttribute("player", evaluation.getPlayer());

        return "evaluations/edit";
    }
    // Update an existing evaluation
    @PostMapping("/edit/{id}")
    public String updateEvaluation(
            @PathVariable Long id,
            @Valid @ModelAttribute("evaluation") ScoutEvaluation evaluation,
            BindingResult bindingResult,
            Model model) {

        ScoutEvaluation existingEvaluation = evaluationService.findById(id);

        // Check validation errors
        if (bindingResult.hasErrors()) {
            evaluation.setId(id);
            model.addAttribute("player", existingEvaluation.getPlayer());
            return "evaluations/edit";
        }

        existingEvaluation.setScoutName(evaluation.getScoutName());
        existingEvaluation.setTechnicalSkill(evaluation.getTechnicalSkill());
        existingEvaluation.setTeamwork(evaluation.getTeamwork());
        existingEvaluation.setCommunication(evaluation.getCommunication());
        existingEvaluation.setComments(evaluation.getComments());

        evaluationService.save(existingEvaluation);

        return "redirect:/evaluations/player/"
                + existingEvaluation.getPlayer().getId();
    }
    // Delete an existing evaluation
    @PostMapping("/delete/{id}")
    public String deleteEvaluation(@PathVariable Long id) {

        ScoutEvaluation evaluation = evaluationService.findById(id);

        Long playerId = evaluation.getPlayer().getId();

        evaluationService.deleteById(id);

        return "redirect:/evaluations/player/" + playerId;
    }
}