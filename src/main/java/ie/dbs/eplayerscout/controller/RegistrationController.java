package ie.dbs.eplayerscout.controller;

import ie.dbs.eplayerscout.model.AppUser;
import ie.dbs.eplayerscout.service.AppUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    private final AppUserService userService;

    public RegistrationController(AppUserService userService) {
        this.userService = userService;
    }

    // Display the registration form
    @GetMapping
    public String showRegistrationForm() {
        return "register";
    }

    // Register a new player account
    @PostMapping
    public String registerUser(
            @RequestParam String fullName,
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        fullName = fullName.trim();
        username = username.trim();
        email = email.trim();

        model.addAttribute("fullName", fullName);
        model.addAttribute("username", username);
        model.addAttribute("email", email);

        // Validate required fields
        if (fullName.isBlank() || username.isBlank()
                || email.isBlank() || password.isBlank()
                || confirmPassword.isBlank()) {

            model.addAttribute("error",
                    "All fields are required");

            return "register";
        }

        // Validate email format
        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            model.addAttribute("error",
                    "Please enter a valid email address");

            return "register";
        }

        // Validate password length
        if (password.length() < 8) {

            model.addAttribute("error",
                    "Password must contain at least 8 characters");

            return "register";
        }

        // Check BCrypt password size limit
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {

            model.addAttribute("error",
                    "Password is too long");

            return "register";
        }

        // Check if passwords match
        if (!password.equals(confirmPassword)) {

            model.addAttribute("error",
                    "Passwords do not match");

            return "register";
        }

        // Create the new user
        AppUser user = new AppUser();

        user.setFullName(fullName);
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);

        try {

            userService.registerUser(user);

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            return "register";
        }

        return "redirect:/login?registered";
    }
}