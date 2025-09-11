// src\main\java\com\adelahmadi\springit\controller\AuthController.java
package com.adelahmadi.springit.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.adelahmadi.springit.domain.User;
import com.adelahmadi.springit.dto.RegisterRequest;
import com.adelahmadi.springit.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private static final String REGISTER_PATH = "auth/register";

    // Show login form
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    // Show user profile
    @GetMapping("/profile")
    public String profile() {
        return "auth/profile";
    }

    // Show registration form
    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("form", new RegisterRequest());
        return REGISTER_PATH;
    }

    // Handle registration form submission
    @PostMapping("/register")
    public String doRegister(
            @Valid @ModelAttribute("form") RegisterRequest form,
            BindingResult bindingResult,
            Model model) {

        if (!form.getPassword().equals(form.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "password.mismatch",
                    "Password & Password Confirmation do not match.");
        }

        if (bindingResult.hasErrors()) {
            List<String> errors = bindingResult.getAllErrors()
                    .stream()
                    .map(DefaultMessageSourceResolvable::getDefaultMessage)
                    .toList();

            model.addAttribute("errors", errors);
            return REGISTER_PATH;
        }

        try {
            userService.register(form);
            model.addAttribute("success", true);
            // Redirect to login page after successful registration
            return "redirect:/login";
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("email", "email.exists", ex.getMessage());
            List<String> errors = bindingResult.getAllErrors()
                    .stream()
                    .map(DefaultMessageSourceResolvable::getDefaultMessage)
                    .toList();
            model.addAttribute("errors", errors);
            return REGISTER_PATH;
        }
    }

    // Handle account activation
    @GetMapping("/activate/{email}/{activationCode}")
    public String activate(@PathVariable String email, @PathVariable String activationCode) {
        Optional<User> user = userService.findByEmailAndActivationCode(email, activationCode);
        if (user.isPresent()) {
            User newUser = user.get();
            newUser.setEnabled(true);
            userService.saveUser(newUser);
            userService.sendWelcomeEmail(newUser);
            return "auth/activated";
        }
        return "redirect:/";
    }

}
