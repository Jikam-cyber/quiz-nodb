package com.quiz.controller;

import com.quiz.model.*;
import com.quiz.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/quiz")
public class QuizController {

    @Autowired private CategoryService categoryService;
    @Autowired private QuestionService questionService;
    @Autowired private UserService userService;
    @Autowired private ResultService resultService;

    @GetMapping("/start/{categoryId}")
    public String startQuiz(@PathVariable Long categoryId,
                            @RequestParam(defaultValue = "10") int nbQuestions,
                            Model model) {
        Category cat = categoryService.findById(categoryId).orElseThrow();
        List<Question> questions = questionService.findRandom(categoryId, nbQuestions);

        if (questions.isEmpty()) {
            return "redirect:/dashboard";
        }
        model.addAttribute("category", cat);
        model.addAttribute("questions", questions);
        model.addAttribute("totalQuestions", questions.size());
        model.addAttribute("timerMinutes", 5);
        return "quiz/quiz";
    }

    @PostMapping("/submit/{categoryId}")
    public String submitQuiz(@PathVariable Long categoryId,
                             @RequestParam Map<String, String> reponses,
                             @RequestParam(defaultValue = "0") int dureeSecondes,
                             Authentication auth, Model model) {

        Category cat = categoryService.findById(categoryId).orElseThrow();
        User user = userService.findByEmail(auth.getName()).orElseThrow();

        List<Question> questions = new ArrayList<>();
        Map<Long, String> reponsesUser = new HashMap<>();
        Map<Long, Boolean> correctes = new HashMap<>();

        // ✅ CORRECTION : boucle for classique à la place de ifPresent (lambda)
        for (Map.Entry<String, String> entry : reponses.entrySet()) {
            if (entry.getKey().startsWith("q_")) {
                Long qId = Long.parseLong(entry.getKey().substring(2));
                String rep = entry.getValue();

                Optional<Question> optQ = questionService.findById(qId);
                if (optQ.isPresent()) {
                    Question q = optQ.get();
                    questions.add(q);
                    reponsesUser.put(qId, rep);
                    correctes.put(qId, q.getBonneReponse().equals(rep));
                }
            }
        }

        int finalScore = (int) correctes.values().stream().filter(v -> v).count();

        Result result = resultService.enregistrer(
                user.getId(), user.getFullName(),
                cat.getId(), cat.getNom(), cat.getIcone(),
                finalScore, questions.size(), dureeSecondes
        );

        model.addAttribute("result", result);
        model.addAttribute("questions", questions);
        model.addAttribute("reponsesUtilisateur", reponsesUser);
        model.addAttribute("correctes", correctes);
        model.addAttribute("category", cat);
        return "quiz/resultat";
    }

    @GetMapping("/historique")
    public String historique(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName()).orElseThrow();
        model.addAttribute("results", resultService.findByUser(user.getId()));
        model.addAttribute("user", user);
        return "quiz/historique";
    }

    @GetMapping("/classement")
    public String classement(Model model) {
        model.addAttribute("topScores", resultService.findTopScores().stream().limit(20).toList());
        return "quiz/classement";
    }
}