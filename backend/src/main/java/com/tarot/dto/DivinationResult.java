package com.tarot.dto;

import com.tarot.domain.Card;
import com.tarot.domain.CardPosition;
import java.time.Instant;

public record DivinationResult(
    Card card,
    CardPosition position,
    Interpretation interpretation,
    Instant timestamp
) {}
