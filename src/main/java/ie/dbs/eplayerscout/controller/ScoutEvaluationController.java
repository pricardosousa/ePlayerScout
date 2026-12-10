package ie.dbs.eplayerscout.controller;

import ie.dbs.eplayerscout.model.AppUser;
import ie.dbs.eplayerscout.model.PlayerProfile;
import ie.dbs.eplayerscout.model.ScoutEvaluation;
import ie.dbs.eplayerscout.repository.AppUserRepository;
import ie.dbs.eplayerscout.service.PlayerProfileService;
import ie.dbs.eplayerscout.service.ScoutEvaluationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;

@Controller
@RequestMapping("/evaluations")
public class ScoutEvaluationController {

    private final ScoutEvaluationService evaluationService;
    private final PlayerProfileService playerService;
    private final AppUserRepository userRepository;

    public ScoutEvaluationController(
            ScoutEvaluationService evaluationService,
            PlayerProfileService playerService,
            AppUserRepository userRepository) {

        this.evaluationService = evaluationService;
        this.playerService = playerService;
        this.userRepository = userRepository;
    }

    // Find the currently authenticated user
    private AppUser getCurrentUser(Authentication authentication) {

        return userRepository.findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new AccessDeniedException("User not found"));
    }

    // Check if the user can edit the evaluation
    private void checkEditPermission(
            ScoutEvaluation evaluation,
            Authentication authentication) {

        AppUser currentUser = getCurrentUser(authentication);

        // Administrators can edit all evaluations
        if ("ADMIN".equals(currentUser.getRole())) {
            return;
        }

        // Scouts can only edit their own evaluations
        if (!"SCOUT".equals(currentUser.getRole())
                || evaluation.getScout() == null
                || !evaluation.getScout().getId()
                .equals(currentUser.getId())) {

            throw new AccessDeniedException(
                    "You cannot edit this evaluation");
        }
    }

    // Prevent clients from submitting ownership information
    @InitBinder("evaluation")
    public void configureBinding(
            org.springframework.web.bind.WebDataBinder binder) {

        binder.setAllowedFields(
                "technicalSkill",
                "teamwork",
                "communication",
                "comments"
        );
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
            @PathVariable Long playerId,
            Model model,
            Authentication authentication) {

        PlayerProfile player = playerService.findById(playerId);
        AppUser currentUser = getCurrentUser(authentication);

        ScoutEvaluation evaluation = new ScoutEvaluation();

        evaluation.setScout(currentUser);
        evaluation.setScoutName(currentUser.getFullName());

        model.addAttribute("player", player);
        model.addAttribute("evaluation", evaluation);

        return "evaluations/new";
    }

    // Prepare evaluation before validation
    @ModelAttribute("evaluation")
    public ScoutEvaluation prepareEvaluation(
            Authentication authentication) {

        ScoutEvaluation evaluation = new ScoutEvaluation();

        AppUser currentUser = getCurrentUser(authentication);

        evaluation.setScout(currentUser);
        evaluation.setScoutName(currentUser.getFullName());

        return evaluation;
    }

    // Save a new evaluation
    @PostMapping("/save/{playerId}")
    public String saveEvaluation(
            @PathVariable Long playerId,
            @Valid @ModelAttribute("evaluation") ScoutEvaluation evaluation,
            BindingResult bindingResult,
            Model model,
            Authentication authentication) {

        PlayerProfile player = playerService.findById(playerId);
        AppUser currentUser = getCurrentUser(authentication);

        evaluation.setScout(currentUser);
        evaluation.setScoutName(currentUser.getFullName());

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
    public String showEditForm(
            @PathVariable Long id,
            Model model,
            Authentication authentication) {

        ScoutEvaluation evaluation = evaluationService.findById(id);

        checkEditPermission(evaluation, authentication);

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
            Model model,
            Authentication authentication) {

        ScoutEvaluation existingEvaluation =
                evaluationService.findById(id);

        checkEditPermission(existingEvaluation, authentication);

        // Preserve the original evaluation owner
        evaluation.setScout(existingEvaluation.getScout());
        evaluation.setScoutName(existingEvaluation.getScoutName());

        // Check validation errors
        if (bindingResult.hasErrors()) {
            evaluation.setId(id);
            model.addAttribute("player",
                    existingEvaluation.getPlayer());

            return "evaluations/edit";
        }

        existingEvaluation.setTechnicalSkill(
                evaluation.getTechnicalSkill());

        existingEvaluation.setTeamwork(
                evaluation.getTeamwork());

        existingEvaluation.setCommunication(
                evaluation.getCommunication());

        existingEvaluation.setComments(
                evaluation.getComments());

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