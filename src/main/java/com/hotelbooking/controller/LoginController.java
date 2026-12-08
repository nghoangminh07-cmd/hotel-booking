
package com.hotelbooking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    // Display login form
    @GetMapping("/login")
    public String showLoginForm() {
        return "auth/login";
    }
}
