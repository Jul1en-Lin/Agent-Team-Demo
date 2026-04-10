package com.tarot.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void shouldCreateCardWithAllFields() {
        Card card = new Card(
            "fool",
            "愚人",
            "The Fool",
            ArcanaType.MAJOR,
            0,
            "/images/cards/fool.jpg",
            java.util.List.of("开端", "自由", "冒险")
        );

        assertEquals("fool", card.id());
        assertEquals("愚人", card.name());
        assertEquals("The Fool", card.nameEn());
        assertEquals(ArcanaType.MAJOR, card.arcana());
        assertEquals(0, card.number());
        assertEquals("/images/cards/fool.jpg", card.imageUrl());
        assertEquals(3, card.keywords().size());
    }
}
