package com.springlearning.QuizApp.controller;

import com.springlearning.QuizApp.model.Question;
import com.springlearning.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;


    @GetMapping("/allQuestions")
    public List<Question> allQuestions()
    {
        return questionService.getAllQuestions();
    }

        @GetMapping("/category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable String category)
    {
        return questionService.getQuestionsByCategory(category);
    }
    @GetMapping("/id/{id}")
    public Question getQuestionsByCategory(@PathVariable Integer id)
    {
        return questionService.getQuestionsById(id);
    }
    
}
