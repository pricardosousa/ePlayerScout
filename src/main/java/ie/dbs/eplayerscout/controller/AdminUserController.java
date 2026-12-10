package ie.dbs.eplayerscout.controller;

import ie.dbs.eplayerscout.model.AppUser;
import ie.dbs.eplayerscout.service.AppUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.AccessDeniedException;
@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    private final AppUserService userService;

    public AdminUserController(AppUserService userService) {
        this.userService = userService;
    }

    // Display all registered users
    @GetMapping
    public String listUsers(Model model) {

        model.addAttribute("users", userService.findAll());

        return "admin/users/list";
    }

    // Display the new scout form
    @GetMapping("/new")
    public String newScout(Model model) {

        model.addAttribute("user", new AppUser());

        return "admin/users/new";
    }

    // Create a new scout account
    @PostMapping("/save")
    public String saveScout(
            @RequestParam String fullName,
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        AppUser user = new AppUser();

        user.setFullName(fullName.trim());
        user.setUsername(username.trim());
        user.setEmail(email.trim());

        // Validate required fields
        if (fullName.isBlank() || username.isBlank()
                || email.isBlank() || password.isBlank()) {

            model.addAttribute("error", "All fields are required");
            model.addAttribute("user", user);

            return "admin/users/new";
        }

        // Validate email format
        if (!email.trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            model.addAttribute("error", "Invalid email address");
            model.addAttribute("user", user);

            return "admin/users/new";
        }

        // Validate password length
        if (password.length() < 8
                || password.getBytes(
                java.nio.charset.StandardCharsets.UTF_8).length > 72) {

            model.addAttribute("error",
                    "Password must have at least 8 characters and a maximum of 72 bytes");

            model.addAttribute("user", user);

            return "admin/users/new";
        }

        // Check password confirmation
        if (!password.equals(confirmPassword)) {

            model.addAttribute("error", "Passwords do not match");
            model.addAttribute("user", user);

            return "admin/users/new";
        }

        try {

            user.setPassword(password);
            userService.createScout(user);

        } catch (IllegalArgumentException ex) {

            user.setPassword(null);

            model.addAttribute("error", ex.getMessage());
            model.addAttribute("user", user);

            return "admin/users/new";
        }

        return "redirect:/admin/users";
    }
    // Display the password reset form
    @GetMapping("/{id}/reset-password")
    public String showResetPasswordForm(
            @PathVariable Long id,
            Model model) {

        AppUser user = userService.findById(id);

        if ("ADMIN".equals(user.getRole())) {
            throw new AccessDeniedException("Access denied");
        }

        model.addAttribute("user", user);

        return "admin/users/reset-password";
    }
    // Reset the selected user's password
    @PostMapping("/{id}/reset-password")
    public String resetPassword(
            @PathVariable Long id,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword,
            Model model) {

        AppUser user = userService.findById(id);

        if ("ADMIN".equals(user.getRole())) {
            throw new AccessDeniedException("Access denied");
        }

        model.addAttribute("user", user);

        // Check password confirmation
        if (!newPassword.equals(confirmPassword)) {

            model.addAttribute("error",
                    "Passwords do not match");

            return "admin/users/reset-password";
        }

        try {

            userService.resetPassword(id, newPassword);

        } catch (IllegalArgumentException ex) {

            model.addAttribute("error", ex.getMessage());

            return "admin/users/reset-password";
        }

        return "redirect:/admin/users?passwordReset";
    }
}