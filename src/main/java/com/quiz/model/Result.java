package com.quiz.model;

import java.time.LocalDateTime;

public class Result {
    private Long id;
    private Long userId;
    private Long categoryId;
    private String categoryNom;
    private String categoryIcone;
    private int score;
    private int totalQuestions;
    private double pourcentage;
    private LocalDateTime dateQuiz = LocalDateTime.now();
    private int dureeSecondes;
    private String userNom;

    public Result() {}

    public Result(Long id, Long userId, Long categoryId, String categoryNom, String categoryIcone,
              int score, int totalQuestions, int dureeSecondes) {
        this.id = id;
        this.userId = userId;
        this.categoryId = categoryId;
        this.categoryNom = categoryNom;
        this.categoryIcone = categoryIcone;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.dureeSecondes = dureeSecondes;
        this.pourcentage = totalQuestions > 0 ? (score * 100.0 / totalQuestions) : 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public String getCategoryNom() { return categoryNom; }
    public void setCategoryNom(String categoryNom) { this.categoryNom = categoryNom; }

    public String getCategoryIcone() { return categoryIcone; }
    public void setCategoryIcone(String categoryIcone) { this.categoryIcone = categoryIcone; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }

    public double getPourcentage() { return pourcentage; }
    public void setPourcentage(double pourcentage) { this.pourcentage = pourcentage; }

    public LocalDateTime getDateQuiz() { return dateQuiz; }
    public void setDateQuiz(LocalDateTime dateQuiz) { this.dateQuiz = dateQuiz; }

    public int getDureeSecondes() { return dureeSecondes; }
    public void setDureeSecondes(int dureeSecondes) { this.dureeSecondes = dureeSecondes; }

    public String getUserNom() { return userNom; }
    public void setUserNom(String userNom) { this.userNom = userNom; }

    public String getMention() {
        if (pourcentage >= 90) return "Excellent";
        else if (pourcentage >= 75) return "Très Bien";
        else if (pourcentage >= 60) return "Bien";
        else if (pourcentage >= 50) return "Passable";
        else return "Insuffisant";
    }

    public String getCouleurMention() {
        if (pourcentage >= 90) return "success";
        else if (pourcentage >= 75) return "primary";
        else if (pourcentage >= 60) return "info";
        else if (pourcentage >= 50) return "warning";
        else return "danger";
    }
}
// Note: userNom is used in classement (needs user lookup or denormalized)
