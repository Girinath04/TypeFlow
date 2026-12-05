package com.typeflow.typeflow.Controller;

import org.springframework.web.bind.annotation.*;
import com.typeflow.typeflow.service.TypingService;
import com.typeflow.typeflow.service.AuthService;
import com.typeflow.typeflow.model.TypingResult;
import com.typeflow.typeflow.config.AuthProviderImpl;
import com.zc.auth.CatalystSDK;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@RestController
public class TypingController {

    private final TypingService typingService;
    private final AuthService authService;

    public TypingController(TypingService typingService,
                            AuthService authService) {
        this.typingService = typingService;
        this.authService = authService;
    }

    @GetMapping("/api/paragraph")
    public String getParagraph() {
        return typingService.getRandomParagraph();
    }

    @GetMapping("/api/results")
    public List<TypingResult> getAllResults(
            HttpServletRequest request) throws Exception {

        CatalystSDK.init(new AuthProviderImpl(request));

        Long userId = authService.getCurrentUserId();

        return typingService.getAllResults(userId);
    }

    @PostMapping("/api/results")
    public TypingResult saveResult(
            @RequestBody TypingResult result,
            HttpServletRequest request) throws Exception {

        CatalystSDK.init(new AuthProviderImpl(request));

        Long userId = authService.getCurrentUserId();

        result.userId = userId;

        return typingService.saveResult(result);
    }
}