package com.quiz.controller;

import com.quiz.model.User;
import com.quiz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired private UserService userService;

    @GetMapping("/")
    public String home() { return "redirect:/dashboard"; }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout, Model model) {
        if (error  != null) model.addAttribute("error",   "Email ou mot de passe incorrect");
        if (logout != null) model.addAttribute("message", "Déconnexion réussie !");
        return "auth/login";
    }

    @GetMapping("/inscription")
    public String inscriptionPage(Model model) {
        model.addAttribute("user", new User());
        return "auth/inscription";
    }

    @PostMapping("/inscription")
    public String inscrire(@ModelAttribute User user,
                           RedirectAttributes ra, Model model) {
        if (user.getNom() == null || user.getNom().isBlank() ||
            user.getPrenom() == null || user.getPrenom().isBlank() ||
            user.getEmail() == null || user.getEmail().isBlank() ||
            user.getPassword() == null || user.getPassword().length() < 6) {
            model.addAttribute("error", "Tous les champs sont requis (mot de passe min 6 caractères)");
            return "auth/inscription";
        }
        try {
            userService.inscrire(user);
            ra.addFlashAttribute("success", "Inscription réussie ! Connectez-vous.");
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "auth/inscription";
        }
    }
}
