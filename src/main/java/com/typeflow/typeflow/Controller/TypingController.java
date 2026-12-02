package com.typeflow.typeflow.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.typeflow.typeflow.service.TypingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.typeflow.typeflow.model.TypingResult;
import java.util.List;
@RestController
public class TypingController {

    private final TypingService typingService;

    public TypingController(TypingService typingService) {
        this.typingService = typingService;
    }

    @GetMapping("/api/results")
    public List<TypingResult> getAllResults() {
        return typingService.getAllResults();
    }

    @GetMapping("/api/paragraph")
    public String getParagraph() {
        return typingService.getRandomParagraph();
    }

    @PostMapping("/api/results")
    public TypingResult saveResult(@RequestBody TypingResult result) {

        return typingService.saveResult(result);

    }
}