package com.quiz.service;

import com.quiz.data.DataStore;
import com.quiz.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired private DataStore store;

    public List<Question> findAll()                          { return store.getQuestions(); }
    public Optional<Question> findById(Long id)              { return store.findQuestionById(id); }
    public List<Question> findByCategoryId(Long catId)       { return store.getQuestionsByCategory(catId); }
    public List<Question> findRandom(Long catId, int max)    { return store.getRandomQuestions(catId, max); }
    public Question save(Question q)                         { return store.saveQuestion(q); }
    public void delete(Long id)                              { store.deleteQuestion(id); }
}
