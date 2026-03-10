package com.quiz.model;

public class Question {
    private Long id;
    private String intitule;
    private String propositionA;
    private String propositionB;
    private String propositionC;
    private String propositionD;
    private String bonneReponse; // "A", "B", "C" ou "D"
    private Long categoryId;

    public Question() {}

    public Question(Long id, String intitule, String pA, String pB, String pC, String pD,
                    String bonneReponse, Long categoryId) {
        this.id = id;
        this.intitule = intitule;
        this.propositionA = pA;
        this.propositionB = pB;
        this.propositionC = pC;
        this.propositionD = pD;
        this.bonneReponse = bonneReponse;
        this.categoryId = categoryId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIntitule() { return intitule; }
    public void setIntitule(String intitule) { this.intitule = intitule; }

    public String getPropositionA() { return propositionA; }
    public void setPropositionA(String propositionA) { this.propositionA = propositionA; }

    public String getPropositionB() { return propositionB; }
    public void setPropositionB(String propositionB) { this.propositionB = propositionB; }

    public String getPropositionC() { return propositionC; }
    public void setPropositionC(String propositionC) { this.propositionC = propositionC; }

    public String getPropositionD() { return propositionD; }
    public void setPropositionD(String propositionD) { this.propositionD = propositionD; }

    public String getBonneReponse() { return bonneReponse; }
    public void setBonneReponse(String bonneReponse) { this.bonneReponse = bonneReponse; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public String getPropositionByLetter(String letter) {
        return switch (letter) {
            case "A" -> propositionA;
            case "B" -> propositionB;
            case "C" -> propositionC;
            case "D" -> propositionD;
            default -> "";
        };
    }
}
