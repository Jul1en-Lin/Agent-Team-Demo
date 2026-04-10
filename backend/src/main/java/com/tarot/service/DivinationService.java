package com.tarot.service;

import com.tarot.data.CardDataLoader;
import com.tarot.domain.Card;
import com.tarot.domain.CardPosition;
import com.tarot.dto.DivinationRequest;
import com.tarot.dto.DivinationResult;
import com.tarot.dto.Interpretation;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Random;

@Service
public class DivinationService {

    private final CardDataLoader cardDataLoader;
    private final Random random = new Random();

    public DivinationService(CardDataLoader cardDataLoader) {
        this.cardDataLoader = cardDataLoader;
    }

    public DivinationResult performDivination(DivinationRequest request) {
        // 1. 随机选择一张牌
        List<Card> allCards = cardDataLoader.getAllCards();
        Card drawnCard = allCards.get(random.nextInt(allCards.size()));

        // 2. 判定正逆位（50% 概率）
        CardPosition position = determinePosition();

        // 3. 获取解读
        Interpretation interpretation = getInterpretation(
            drawnCard, position, request.language(), request.questionType()
        );

        // 4. 组装结果
        return new DivinationResult(drawnCard, position, interpretation, Instant.now());
    }

    private CardPosition determinePosition() {
        return random.nextDouble() < 0.5 ? CardPosition.UPRIGHT : CardPosition.REVERSED;
    }

    private Interpretation getInterpretation(Card card, CardPosition position,
                                             String language, String questionType) {
        // 从 cardDataLoader 获取原始数据
        String title = position == CardPosition.UPRIGHT
            ? (language.equals("zh") ? "正位 - " : "Upright - ") + card.name()
            : (language.equals("zh") ? "逆位 - " : "Reversed - ") + card.name();

        // 这里简化处理，实际应从 JSON 中读取
        String meaning = position == CardPosition.UPRIGHT
            ? "正位的积极含义..."
            : "逆位的警示含义...";

        String advice = "保持开放心态，相信自己的直觉。";

        return new Interpretation(title, meaning, advice);
    }
}
