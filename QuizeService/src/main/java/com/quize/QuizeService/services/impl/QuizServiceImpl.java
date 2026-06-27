package com.quize.QuizeService.services.impl;

import com.quize.QuizeService.entities.Quize;
import com.quize.QuizeService.repositories.QuizRepository;
import com.quize.QuizeService.services.QuestionClient;
import com.quize.QuizeService.services.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService {


    private QuizRepository quizRepository;


    private QuestionClient questionClient;

    public QuizServiceImpl(QuizRepository quizRepository, QuestionClient questionClient) {
        this.quizRepository = quizRepository;
        this.questionClient = questionClient;
    }




    @Override
    public Quize add(Quize quize) {
        return quizRepository.save(quize);
    }

    @Override
    public List<Quize> get() {
        List<Quize> quizes = quizRepository.findAll();

        List<Quize>newQuizeList = quizes.stream().map(quize -> {
            quize.setQuestions(questionClient.getQuestionOfQuize(quize.getId()));
            return quize;

        }).collect(Collectors.toList());
        return newQuizeList;
    }

    @Override
    public Quize get(Long id) {
        Quize quiz = quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quize not found"));
        quiz.setQuestions(questionClient.getQuestionOfQuize(quiz.getId()));



        return quiz;


    }
}
