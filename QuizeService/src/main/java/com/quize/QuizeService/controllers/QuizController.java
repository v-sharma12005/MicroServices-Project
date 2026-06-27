package com.quize.QuizeService.controllers;

import com.quize.QuizeService.entities.Quize;
import com.quize.QuizeService.services.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quize")
public class QuizController {


    private QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

     //create
    @PostMapping
    public Quize create(@RequestBody Quize quize){
        return quizService.add(quize);


    }

    // get all
    @GetMapping
    public List<Quize> get(){
        return quizService.get();
    }

    @GetMapping("/{id}")
    public Quize getOne(@PathVariable Long id){
        return quizService.get(id);
    }



}
