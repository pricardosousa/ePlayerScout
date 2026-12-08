package ie.dbs.eplayerscout.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    // Display the custom login page
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}