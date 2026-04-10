package com.tarot.controller;

import com.tarot.data.CardDataLoader;
import com.tarot.domain.Card;
import com.tarot.dto.ApiResponse;
import com.tarot.exception.CardNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/cards")
public class CardsController {

    private final CardDataLoader cardDataLoader;

    public CardsController(CardDataLoader cardDataLoader) {
        this.cardDataLoader = cardDataLoader;
    }

    @GetMapping
    public ApiResponse<List<Card>> getAllCards(
            @RequestParam(defaultValue = "all") String arcana) {
        List<Card> cards = cardDataLoader.getAllCards();

        if (!"all".equalsIgnoreCase(arcana)) {
            cards = cards.stream()
                .filter(c -> c.arcana().name().equalsIgnoreCase(arcana))
                .collect(Collectors.toList());
        }

        return ApiResponse.success(cards);
    }

    @GetMapping("/{id}")
    public ApiResponse<Card> getCardById(@PathVariable String id) {
        Card card = cardDataLoader.getCardById(id);
        if (card == null) {
            throw new CardNotFoundException(id);
        }
        return ApiResponse.success(card);
    }
}
