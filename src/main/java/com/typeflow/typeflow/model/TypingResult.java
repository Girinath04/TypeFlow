package com.typeflow.typeflow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class TypingResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public int totalWords;
    public int correctWords;
    public int incorrectWords;
    public int wpm;
    public double accuracy;
}