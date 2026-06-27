package com.question.QuestionService.controllers;

import com.question.QuestionService.entities.Question;
import com.question.QuestionService.services.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {


    private QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    //create
    @PostMapping
    public Question create(@RequestBody Question question){

        return questionService.create(question);

    }
    //get all
    @GetMapping
    public List<Question> getAll(){
        return questionService.getAll();
    }



    @GetMapping("/{questionId}")
    public Question getAll(@PathVariable Long questionId){
        return questionService.getOne(questionId);
    }

    //get All question of specific quize

    @GetMapping("/quize/{quizeId}")
    public List<Question> getQuestionOfQuize(@PathVariable Long quizeId){
        return questionService.getQuestionOfQuize(quizeId);

    }





}
