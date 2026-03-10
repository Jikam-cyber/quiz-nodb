package com.quiz.controller;

import com.quiz.model.User;
import com.quiz.model.Result;
import com.quiz.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired private CategoryService categoryService;
    @Autowired private UserService userService;
    @Autowired private ResultService resultService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName()).orElseThrow();
        List<Result> results = resultService.findByUser(user.getId());

        double moyenne = results.stream()
                .mapToDouble(Result::getPourcentage)
                .average().orElse(0);

        model.addAttribute("user", user);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("recentResults", results.stream().limit(5).toList());
        model.addAttribute("totalQuiz", results.size());
        model.addAttribute("moyenne", String.format("%.1f", moyenne));
        return "dashboard";
    }
}
