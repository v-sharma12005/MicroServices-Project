package com.quize.QuizeService.services;


import com.quize.QuizeService.entities.Question;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

//@FeignClient(url = "http://localhost:8083",value = "Question-Client")
@FeignClient(name = "QUESTION-SERVICE")
public interface QuestionClient {


    @GetMapping("/question/quize/{quizeId}")
    List<Question> getQuestionOfQuize(@PathVariable Long quizeId);




}
