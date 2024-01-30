package com.zt.user.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// PasswordResetController.java
@Controller
public class PasswordResetController {

    @GetMapping("/reset-password")
    public String showResetPasswordForm() {
        return "reset-password";
    }

    @PostMapping("/reset-password")
    public String sendPasswordResetEmail(@RequestParam String email) {
        // Implement logic to send a password reset email
        // You may generate a unique token, store it in the database, and send it via email
        // The user will click a link with the token to reset the password

        return "redirect:/login";
    }
}
