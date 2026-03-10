package com.quiz.service;

import com.quiz.data.DataStore;
import com.quiz.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {
    @Autowired private DataStore store;

    public Result enregistrer(Long userId, String userNom, Long catId, String catNom, String catIcone,
                          int score, int total, int duree) {
        Result result = new Result(null, userId, catId, catNom, catIcone, score, total, duree);
        result.setUserNom(userNom);
        return store.saveResult(result);
    }

    public List<Result> findByUser(Long userId)  { return store.getResultsByUser(userId); }
    public List<Result> findTopScores()          { return store.getTopScores(); }
    public List<Result> findAll()                { return store.getResults(); }
}
