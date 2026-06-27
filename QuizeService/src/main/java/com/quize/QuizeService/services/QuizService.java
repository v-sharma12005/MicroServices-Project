package com.quize.QuizeService.services;


import com.quize.QuizeService.entities.Quize;

import java.util.List;

public interface QuizService {

    Quize add(Quize quize);

    List<Quize> get();

    Quize get(Long id);




}
