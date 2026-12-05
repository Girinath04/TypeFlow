package com.typeflow.typeflow.service;

import org.springframework.stereotype.Service;
import java.util.Random;
import com.typeflow.typeflow.repository.TypingRepository;
import com.typeflow.typeflow.model.TypingResult;
import java.util.List;

@Service
public class TypingService {

    private final TypingRepository typingRepository;

    public TypingService(TypingRepository typingRepository) {
        this.typingRepository = typingRepository;
    }

    public TypingResult saveResult(TypingResult result) {
        if (result.totalWords <= 0) {
            throw new IllegalArgumentException("Empty typing result");
        }
        result.id = null;
        return typingRepository.save(result);
    }

    private final String[] sentences = {
            "Practice every day to improve your typing speed.",
            "Technology is changing the way we live and work.",
            "Success comes from patience and continuous effort.",
            "Learning something new every day makes life interesting.",
            "The best way to learn programming is by building projects.",
            "Every mistake is an opportunity to learn something new.",
            "Reading books helps us understand the world better.",
            "Small steps every day lead to great achievements.",
            "Time is one of the most valuable things in life.",
            "A curious mind can discover endless possibilities.",
            "Good habits make difficult tasks easier over time.",
            "Creativity begins with a simple idea.",
            "Knowledge grows when we share it with others.",
            "Stay focused and keep moving towards your goals.",
            "Every challenge teaches us a valuable lesson."
    };

    public String getRandomParagraph() {

        Random random = new Random();

        StringBuilder paragraph = new StringBuilder();

        for (int i = 0; i < 15; i++) {

            int index = random.nextInt(sentences.length);

            paragraph.append(sentences[index]);

            paragraph.append(" ");
        }

        return paragraph.toString().trim();
    }

    public List<TypingResult> getAllResults(Long userId) {
        return typingRepository.findByUserId(userId);
    }
}