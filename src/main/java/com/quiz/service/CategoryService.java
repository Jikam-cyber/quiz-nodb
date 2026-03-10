package com.quiz.service;

import com.quiz.data.DataStore;
import com.quiz.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired private DataStore store;

    public List<Category> findAll()              { return store.getCategories(); }
    public Optional<Category> findById(Long id)  { return store.findCategoryById(id); }
    public Category save(Category c)             { return store.saveCategory(c); }
    public void delete(Long id)                  { store.deleteCategory(id); }
}
