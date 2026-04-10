package com.tarot.service;

import com.tarot.data.CardDataLoader;
import com.tarot.domain.CardPosition;
import com.tarot.dto.DivinationRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DivinationServiceProbabilityTest {

    @Mock
    private CardDataLoader cardDataLoader;

    private DivinationService divinationService;

    @BeforeEach
    void setUp() {
        divinationService = new DivinationService(cardDataLoader);
    }

    @Test
    void shouldMaintainUprightReversedDistribution() {
        // Given - 模拟 78 张牌
        List<com.tarot.domain.Card> mockCards = IntStream.range(0, 78)
            .mapToObj(i -> new com.tarot.domain.Card(
                "card-" + i,
                "牌 " + i,
                "Card " + i,
                com.tarot.domain.ArcanaType.MAJOR,
                i,
                "/images/card" + i + ".jpg",
                List.of("keyword")
            ))
            .toList();

        when(cardDataLoader.getAllCards()).thenReturn(mockCards);

        // When - 执行 1000 次抽牌
        int iterations = 1000;
        long uprightCount = IntStream.range(0, iterations)
            .mapToObj(i -> divinationService.performDivination(
                new DivinationRequest("zh", "general")
            ))
            .filter(r -> r.position() == CardPosition.UPRIGHT)
            .count();

        long reversedCount = iterations - uprightCount;

        // Then - 验证分布接近 50/50
        double uprightRatio = (double) uprightCount / iterations;
        assertTrue(uprightRatio >= 0.45 && uprightRatio <= 0.55,
            String.format("Upright ratio %.2f should be close to 0.5", uprightRatio));

        System.out.println("Upright: " + uprightCount + ", Reversed: " + reversedCount);
    }

    @Test
    void shouldDistributeCardsUniformly() {
        // Given - 模拟 3 张牌以便统计
        List<com.tarot.domain.Card> mockCards = List.of(
            new com.tarot.domain.Card("card-1", "牌1", "Card1",
                com.tarot.domain.ArcanaType.MAJOR, 1, "/images/1.jpg", List.of("k")),
            new com.tarot.domain.Card("card-2", "牌2", "Card2",
                com.tarot.domain.ArcanaType.MAJOR, 2, "/images/2.jpg", List.of("k")),
            new com.tarot.domain.Card("card-3", "牌3", "Card3",
                com.tarot.domain.ArcanaType.MAJOR, 3, "/images/3.jpg", List.of("k"))
        );

        when(cardDataLoader.getAllCards()).thenReturn(mockCards);

        // When - 执行 300 次抽牌
        int iterations = 300;
        Map<String, Long> cardCounts = IntStream.range(0, iterations)
            .mapToObj(i -> divinationService.performDivination(
                new DivinationRequest("zh", "general")
            ))
            .collect(Collectors.groupingBy(
                r -> r.card().id(),
                Collectors.counting()
            ));

        // Then - 验证每张牌都有被抽到
        assertEquals(3, cardCounts.size(), "All cards should be drawn");
        cardCounts.forEach((id, count) -> {
            assertTrue(count > 0, "Card " + id + " should be drawn at least once");
            // 理想情况下每张牌约 100 次 (300/3)
            assertTrue(count >= 50, "Card " + id + " should have reasonable distribution");
        });
    }
}
