package com.fit.tracker.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
@RequiredArgsConstructor
public class AIController {

    private final AIService aiService;

    @PostMapping("/{idUser}")
    public ResponseEntity<AnalysisResponse> analyze(
            @PathVariable Long idUser,
            @RequestBody AnalysisRequest request
                                                   ) {
        String result = aiService.analyze(idUser, request.prompt());
        return ResponseEntity.ok(new AnalysisResponse(result));
    }

    public record AnalysisRequest(String prompt) {}
    public record AnalysisResponse(String analysis) {}
}