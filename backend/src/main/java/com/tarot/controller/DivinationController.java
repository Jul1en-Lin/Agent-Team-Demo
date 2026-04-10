package com.tarot.controller;

import com.tarot.dto.ApiResponse;
import com.tarot.dto.DivinationRequest;
import com.tarot.dto.DivinationResult;
import com.tarot.service.DivinationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/divination")
public class DivinationController {

    private final DivinationService divinationService;

    public DivinationController(DivinationService divinationService) {
        this.divinationService = divinationService;
    }

    @PostMapping
    public ApiResponse<DivinationResult> performDivination(
            @Valid @RequestBody DivinationRequest request) {
        DivinationResult result = divinationService.performDivination(request);
        return ApiResponse.success(result);
    }
}
