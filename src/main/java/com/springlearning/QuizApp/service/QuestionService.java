package com.springlearning.QuizApp.service;

import com.springlearning.QuizApp.dao.QuestionDao;
import com.springlearning.QuizApp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public List<Question> getAllQuestions() {
        return questionDao.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionDao.findByCategory(category);
    }

    public Question getQuestionsById(Integer id)
    {

        return questionDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));

    }
}
