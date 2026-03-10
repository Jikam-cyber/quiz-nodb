package com.quiz.controller;

import com.quiz.model.*;
import com.quiz.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private CategoryService categoryService;
    @Autowired private QuestionService questionService;
    @Autowired private UserService userService;
    @Autowired private ResultService resultService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalCategories", categoryService.findAll().size());
        model.addAttribute("totalQuestions",  questionService.findAll().size());
        model.addAttribute("totalUsers",      userService.findAll().size());
        model.addAttribute("totalResults",    resultService.findAll().size());
        return "admin/dashboard";
    }

    // ── Catégories ──────────────────────────────────────────────────────────
    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("newCategory", new Category());
        return "admin/categories";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@ModelAttribute Category cat, RedirectAttributes ra) {
        if (cat.getNom() == null || cat.getNom().isBlank()) {
            ra.addFlashAttribute("error", "Le nom est requis");
            return "redirect:/admin/categories";
        }
        categoryService.save(cat);
        ra.addFlashAttribute("success", "Catégorie enregistrée !");
        return "redirect:/admin/categories";
    }

    @GetMapping("/categories/edit/{id}")
    public String editCategory(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.findById(id).orElseThrow());
        return "admin/edit-category";
    }

    @PostMapping("/categories/update/{id}")
    public String updateCategory(@PathVariable Long id,
                                  @ModelAttribute Category cat, RedirectAttributes ra) {
        cat.setId(id);
        categoryService.save(cat);
        ra.addFlashAttribute("success", "Catégorie mise à jour !");
        return "redirect:/admin/categories";
    }

    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes ra) {
        categoryService.delete(id);
        ra.addFlashAttribute("success", "Catégorie supprimée !");
        return "redirect:/admin/categories";
    }

    // ── Questions ────────────────────────────────────────────────────────────
    @GetMapping("/questions")
    public String listQuestions(@RequestParam(required = false) Long categoryId, Model model) {
        model.addAttribute("questions", categoryId != null
                ? questionService.findByCategoryId(categoryId)
                : questionService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("selectedCategory", categoryId);
        return "admin/questions";
    }

    @GetMapping("/questions/new")
    public String newQuestion(Model model) {
        model.addAttribute("question", new Question());
        model.addAttribute("categories", categoryService.findAll());
        return "admin/question-form";
    }

    @PostMapping("/questions/save")
    public String saveQuestion(@ModelAttribute Question q, RedirectAttributes ra) {
        questionService.save(q);
        ra.addFlashAttribute("success", "Question enregistrée !");
        return "redirect:/admin/questions";
    }

    @GetMapping("/questions/edit/{id}")
    public String editQuestion(@PathVariable Long id, Model model) {
        model.addAttribute("question", questionService.findById(id).orElseThrow());
        model.addAttribute("categories", categoryService.findAll());
        return "admin/question-form";
    }

    @PostMapping("/questions/update/{id}")
    public String updateQuestion(@PathVariable Long id,
                                  @ModelAttribute Question q, RedirectAttributes ra) {
        q.setId(id);
        questionService.save(q);
        ra.addFlashAttribute("success", "Question mise à jour !");
        return "redirect:/admin/questions";
    }

    @GetMapping("/questions/delete/{id}")
    public String deleteQuestion(@PathVariable Long id, RedirectAttributes ra) {
        questionService.delete(id);
        ra.addFlashAttribute("success", "Question supprimée !");
        return "redirect:/admin/questions";
    }

    // ── Utilisateurs ─────────────────────────────────────────────────────────
    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes ra) {
        userService.delete(id);
        ra.addFlashAttribute("success", "Utilisateur supprimé !");
        return "redirect:/admin/users";
    }
}
