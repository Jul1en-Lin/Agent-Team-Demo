package com.tarot.domain;

import java.util.List;

public record Card(
    String id,
    String name,
    String nameEn,
    ArcanaType arcana,
    Integer number,
    String imageUrl,
    List<String> keywords
) {}
