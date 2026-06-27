package com.quize.QuizeService.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quize-test")
public class TestController {

    @GetMapping
    public String quizeTest(){
        return "This is quize test controller";
    }

}
