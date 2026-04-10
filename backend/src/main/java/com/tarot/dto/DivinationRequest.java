package com.tarot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record DivinationRequest(
    @NotBlank(message = "Language is required")
    @Pattern(regexp = "^(zh|en)$", message = "Language must be 'zh' or 'en'")
    String language,

    @NotBlank(message = "Question type is required")
    @Pattern(regexp = "^(general|love|career|health)$", message = "Invalid question type")
    String questionType
) {}
