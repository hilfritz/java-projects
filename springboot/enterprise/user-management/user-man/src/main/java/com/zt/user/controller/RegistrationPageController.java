package com.zt.user.controller;

import com.zt.user.entity.User;
import com.zt.user.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

// RegistrationController.java
@Controller
public class RegistrationPageController {

    @Autowired
    private UserRepository userRepository;

    public String showRegistrationForm() {

        return "index";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") @Valid User user,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        // Check if username or email is already taken
        if (userRepository.findByUsername(user.getUsername()).isPresent() ||
                userRepository.findByEmail(user.getEmail()).isPresent()) {
            bindingResult.rejectValue("username", "error.user", "Username or email is already taken");
            return "register";
        }

        // Save the user to the database (you may also encode the password)
        userRepository.save(user);

        // Redirect to a confirmation page or login page
        return "redirect:/login";
    }
}
