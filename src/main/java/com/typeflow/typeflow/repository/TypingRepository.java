package com.typeflow.typeflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.typeflow.typeflow.model.TypingResult;

public interface TypingRepository
        extends JpaRepository<TypingResult, Long> {

}