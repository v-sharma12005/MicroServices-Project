package com.quize.QuizeService.repositories;

import com.quize.QuizeService.entities.Quize;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository extends JpaRepository<Quize,Long> {
}
