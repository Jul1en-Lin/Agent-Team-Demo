package com.tarot.data;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tarot.domain.ArcanaType;
import com.tarot.domain.Card;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class CardDataLoader {

    private final List<Card> cards = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostConstruct
    public void loadAllCards() {
        try {
            ClassPathResource resource = new ClassPathResource("data/tarot-cards.json");
            JsonNode root = objectMapper.readTree(resource.getInputStream());
            JsonNode cardsNode = root.get("cards");

            for (JsonNode cardNode : cardsNode) {
                cards.add(parseCard(cardNode));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load tarot cards data", e);
        }
    }

    private Card parseCard(JsonNode node) {
        String id = node.get("id").asText();
        JsonNode nameNode = node.get("name");
        String nameZh = nameNode.get("zh").asText();
        String nameEn = nameNode.get("en").asText();
        ArcanaType arcana = ArcanaType.valueOf(node.get("arcana").asText().toUpperCase());
        int number = node.get("number").asInt();
        String image = "/images/cards/" + node.get("image").asText();

        JsonNode keywordsNode = node.get("keywords").get("zh");
        List<String> keywords = new ArrayList<>();
        for (JsonNode kw : keywordsNode) {
            keywords.add(kw.asText());
        }

        return new Card(id, nameZh, nameEn, arcana, number, image, keywords);
    }

    public List<Card> getAllCards() {
        return new ArrayList<>(cards);
    }

    public Card getCardById(String id) {
        return cards.stream()
            .filter(c -> c.id().equals(id))
            .findFirst()
            .orElse(null);
    }
}
