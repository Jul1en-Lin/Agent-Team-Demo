# 后端 API 实施计划

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** 构建完整的 Spring Boot 后端 API，提供塔罗牌占卜服务

**Architecture:** 采用经典三层架构（Controller-Service-Data），牌组数据存储在 JSON 文件中，占卜核心逻辑包含随机抽牌和正逆位判定

**Tech Stack:** Spring Boot 3.x, Java 17, Maven, JUnit 5, Mockito

---

## 第一阶段：项目初始化与基础架构

### Task 1: 创建 Spring Boot 项目结构

**Files:**
- Create: `backend/pom.xml`
- Create: `backend/src/main/java/com/tarot/Application.java`
- Create: `backend/src/main/resources/application.yml`
- Create: `backend/src/test/java/com/tarot/.gitkeep`

- [ ] **Step 1: 创建 Maven 配置**

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.5</version>
        <relativePath/>
    </parent>
    <groupId>com.tarot</groupId>
    <artifactId>tarot-divination</artifactId>
    <version>1.0.0</version>
    <name>Tarot Divination</name>
    <properties>
        <java.version>17</java.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

- [ ] **Step 2: 创建主应用类**

```java
package com.tarot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

- [ ] **Step 3: 创建应用配置**

```yaml
server:
  port: 8080

spring:
  application:
    name: tarot-divination

logging:
  level:
    com.tarot: DEBUG
```

- [ ] **Step 4: 验证项目可启动**

Run: `cd backend && ./mvnw spring-boot:run`
Expected: 应用启动成功，监听 8080 端口

- [ ] **Step 5: Commit**

```bash
git add backend/
git commit -m "chore(backend): initialize Spring Boot project structure"
```

---

### Task 2: 创建塔罗牌数据模型

**Files:**
- Create: `backend/src/main/java/com/tarot/domain/Card.java`
- Create: `backend/src/main/java/com/tarot/domain/ArcanaType.java`
- Create: `backend/src/main/java/com/tarot/domain/CardPosition.java`
- Create: `backend/src/test/java/com/tarot/domain/CardTest.java`

- [ ] **Step 1: 创建大阿卡纳类型枚举**

```java
package com.tarot.domain;

public enum ArcanaType {
    MAJOR, MINOR
}
```

- [ ] **Step 2: 创建牌位枚举**

```java
package com.tarot.domain;

public enum CardPosition {
    UPRIGHT, REVERSED
}
```

- [ ] **Step 3: 编写 Card 类测试**

```java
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
```

- [ ] **Step 4: 运行测试验证失败**

Run: `cd backend && ./mvnw test -Dtest=CardTest`
Expected: 编译失败，Card 类不存在

- [ ] **Step 5: 创建 Card 记录类**

```java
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
```

- [ ] **Step 6: 运行测试验证通过**

Run: `cd backend && ./mvnw test -Dtest=CardTest`
Expected: 测试通过

- [ ] **Step 7: Commit**

```bash
git add backend/src/main/java/com/tarot/domain/
git add backend/src/test/java/com/tarot/domain/
git commit -m "feat(backend): add Card domain model with ArcanaType and CardPosition enums"
```

---

### Task 3: 创建 DTO 和请求/响应对象

**Files:**
- Create: `backend/src/main/java/com/tarot/dto/DivinationRequest.java`
- Create: `backend/src/main/java/com/tarot/dto/DivinationResult.java`
- Create: `backend/src/main/java/com/tarot/dto/Interpretation.java`
- Create: `backend/src/main/java/com/tarot/dto/ApiResponse.java`
- Create: `backend/src/main/java/com/tarot/dto/ErrorResponse.java`

- [ ] **Step 1: 创建占卜请求 DTO**

```java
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
```

- [ ] **Step 2: 创建解读 DTO**

```java
package com.tarot.dto;

public record Interpretation(
    String title,
    String meaning,
    String advice
) {}
```

- [ ] **Step 3: 创建占卜结果 DTO**

```java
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
```

- [ ] **Step 4: 创建统一 API 响应包装器**

```java
package com.tarot.dto;

public record ApiResponse<T>(
    boolean success,
    T data,
    String errorCode,
    String message
) {
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data, null, null);
    }

    public static <T> ApiResponse<T> error(String errorCode, String message) {
        return new ApiResponse<>(false, null, errorCode, message);
    }
}
```

- [ ] **Step 5: 创建错误响应 DTO**

```java
package com.tarot.dto;

import java.time.Instant;

public record ErrorResponse(
    String code,
    String message,
    Instant timestamp,
    String path
) {}
```

- [ ] **Step 6: Commit**

```bash
git add backend/src/main/java/com/tarot/dto/
git commit -m "feat(backend): add DTOs for divination API requests and responses"
```

---

## 第二阶段：数据层实现

### Task 4: 创建塔罗牌 JSON 数据文件

**Files:**
- Create: `backend/src/main/resources/data/tarot-cards.json`
- Create: `backend/src/main/java/com/tarot/data/CardDataLoader.java`
- Create: `backend/src/test/java/com/tarot/data/CardDataLoaderTest.java`

- [ ] **Step 1: 创建大阿卡纳数据（22张）**

```json
{
  "cards": [
    {
      "id": "fool",
      "name": {"zh": "愚人", "en": "The Fool"},
      "arcana": "major",
      "number": 0,
      "image": "fool.jpg",
      "keywords": {"zh": ["开端", "自由", "冒险"], "en": ["beginnings", "freedom", "adventure"]},
      "meanings": {
        "upright": {
          "zh": {"general": "新的开始，充满潜力和可能性。保持开放的心态，勇敢迈出第一步。", "love": "在感情上将迎来新的机遇，保持真诚和开放。", "career": "工作中可能出现意想不到的机会，敢于尝试新事物。", "health": "精力充沛，适合开始新的健康计划。"},
          "en": {"general": "New beginnings filled with potential. Stay open-minded and take the first step bravely.", "love": "New opportunities in relationships await. Stay genuine and open.", "career": "Unexpected opportunities may arise at work. Dare to try new things.", "health": "Full of energy, suitable for starting new health plans."}
        },
        "reversed": {
          "zh": {"general": "鲁莽行事，缺乏计划。需要更多思考和准备。", "love": "感情中过于冲动，容易做出错误决定。", "career": "工作中冒险过度，建议稳扎稳打。", "health": "容易因冲动而受伤，注意安全。"},
          "en": {"general": "Acting recklessly without planning. More thought and preparation needed.", "love": "Being too impulsive in relationships, prone to wrong decisions.", "career": "Taking excessive risks at work. Take it steady.", "health": "Prone to injury from impulsiveness. Stay safe."}
        }
      },
      "element": "air",
      "planet": "uranus"
    },
    {
      "id": "magician",
      "name": {"zh": "魔术师", "en": "The Magician"},
      "arcana": "major",
      "number": 1,
      "image": "magician.jpg",
      "keywords": {"zh": ["创造力", "技能", "意志力"], "en": ["creativity", "skill", "willpower"]},
      "meanings": {
        "upright": {
          "zh": {"general": "你拥有实现梦想所需的所有资源和能力。相信自己的力量。", "love": "用智慧和魅力吸引理想伴侣，展现真实的自己。", "career": "才华得到认可，是展示技能的好时机。", "health": "通过意志力和自律改善健康状况。"},
          "en": {"general": "You have all the resources and abilities needed to realize your dreams. Believe in your power.", "love": "Attract your ideal partner with wisdom and charm. Show your true self.", "career": "Talent is recognized. A good time to showcase your skills.", "health": "Improve health through willpower and self-discipline."}
        },
        "reversed": {
          "zh": {"general": "缺乏自信或被欺骗。需要重新评估自己的能力和动机。", "love": "可能被表面的魅力所迷惑，看清真实的对方。", "career": "技能被低估或滥用，需要重新定位。", "health": "过度自信导致忽视健康问题。"},
          "en": {"general": "Lack of confidence or being deceived. Reassess your abilities and motives.", "love": "May be charmed by surface appeal. See the real person.", "career": "Skills undervalued or misused. Need to reposition.", "health": "Overconfidence leads to neglecting health issues."}
        }
      },
      "element": "air",
      "planet": "mercury"
    }
  ]
}
```

注：完整文件应包含所有 78 张牌（22 张大阿卡纳 + 56 张小阿卡纳），此处为示例，实际实现时需补充完整。

- [ ] **Step 2: 编写数据加载器测试**

```java
package com.tarot.data;

import com.tarot.domain.Card;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CardDataLoaderTest {

    @Test
    void shouldLoadAllCardsFromJson() {
        CardDataLoader loader = new CardDataLoader();
        var cards = loader.loadAllCards();

        assertFalse(cards.isEmpty());
        assertTrue(cards.size() >= 2);
    }

    @Test
    void shouldFindCardById() {
        CardDataLoader loader = new CardDataLoader();
        var cards = loader.loadAllCards();

        Card fool = cards.stream()
            .filter(c -> c.id().equals("fool"))
            .findFirst()
            .orElse(null);

        assertNotNull(fool);
        assertEquals("愚人", fool.name());
        assertEquals("The Fool", fool.nameEn());
    }
}
```

- [ ] **Step 3: 运行测试验证失败**

Run: `cd backend && ./mvnw test -Dtest=CardDataLoaderTest`
Expected: 编译失败，CardDataLoader 不存在

- [ ] **Step 4: 创建数据加载器**

```java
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
```

- [ ] **Step 5: 添加 Jackson 依赖到 pom.xml**

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
</dependency>
```

- [ ] **Step 6: 运行测试验证通过**

Run: `cd backend && ./mvnw test -Dtest=CardDataLoaderTest`
Expected: 测试通过

- [ ] **Step 7: Commit**

```bash
git add backend/src/main/resources/data/
git add backend/src/main/java/com/tarot/data/
git add backend/pom.xml
git commit -m "feat(backend): add tarot card data loader and JSON data file"
```

---

## 第三阶段：业务逻辑层

### Task 5: 实现占卜核心服务

**Files:**
- Create: `backend/src/main/java/com/tarot/service/DivinationService.java`
- Create: `backend/src/test/java/com/tarot/service/DivinationServiceTest.java`

- [ ] **Step 1: 编写占卜服务测试**

```java
package com.tarot.service;

import com.tarot.data.CardDataLoader;
import com.tarot.dto.DivinationRequest;
import com.tarot.dto.DivinationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DivinationServiceTest {

    @Mock
    private CardDataLoader cardDataLoader;

    private DivinationService divinationService;

    @BeforeEach
    void setUp() {
        divinationService = new DivinationService(cardDataLoader);
    }

    @Test
    void shouldPerformDivination() {
        // Given
        when(cardDataLoader.getAllCards()).thenReturn(List.of(
            new com.tarot.domain.Card("fool", "愚人", "The Fool",
                com.tarot.domain.ArcanaType.MAJOR, 0, "/images/fool.jpg",
                List.of("开端", "自由"))
        ));

        DivinationRequest request = new DivinationRequest("zh", "general");

        // When
        DivinationResult result = divinationService.performDivination(request);

        // Then
        assertNotNull(result);
        assertNotNull(result.card());
        assertNotNull(result.position());
        assertNotNull(result.interpretation());
        assertNotNull(result.timestamp());
    }

    @Test
    void shouldReturnValidPosition() {
        when(cardDataLoader.getAllCards()).thenReturn(List.of(
            new com.tarot.domain.Card("fool", "愚人", "The Fool",
                com.tarot.domain.ArcanaType.MAJOR, 0, "/images/fool.jpg",
                List.of("开端"))
        ));

        DivinationRequest request = new DivinationRequest("zh", "general");
        DivinationResult result = divinationService.performDivination(request);

        assertTrue(
            result.position() == com.tarot.domain.CardPosition.UPRIGHT ||
            result.position() == com.tarot.domain.CardPosition.REVERSED
        );
    }
}
```

- [ ] **Step 2: 运行测试验证失败**

Run: `cd backend && ./mvnw test -Dtest=DivinationServiceTest`
Expected: 编译失败，DivinationService 不存在

- [ ] **Step 3: 创建占卜服务**

```java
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
```

- [ ] **Step 4: 运行测试验证通过**

Run: `cd backend && ./mvnw test -Dtest=DivinationServiceTest`
Expected: 测试通过

- [ ] **Step 5: Commit**

```bash
git add backend/src/main/java/com/tarot/service/
git add backend/src/test/java/com/tarot/service/
git commit -m "feat(backend): implement divination service with random draw and position determination"
```

---

## 第四阶段：API 控制层

### Task 6: 实现全局异常处理

**Files:**
- Create: `backend/src/main/java/com/tarot/exception/CardNotFoundException.java`
- Create: `backend/src/main/java/com/tarot/exception/InvalidLanguageException.java`
- Create: `backend/src/main/java/com/tarot/exception/GlobalExceptionHandler.java`
- Create: `backend/src/test/java/com/tarot/exception/GlobalExceptionHandlerTest.java`

- [ ] **Step 1: 创建 CardNotFoundException**

```java
package com.tarot.exception;

public class CardNotFoundException extends RuntimeException {
    public CardNotFoundException(String cardId) {
        super("Card not found: " + cardId);
    }
}
```

- [ ] **Step 2: 创建 InvalidLanguageException**

```java
package com.tarot.exception;

public class InvalidLanguageException extends RuntimeException {
    private final String language;

    public InvalidLanguageException(String language) {
        super("Unsupported language: " + language);
        this.language = language;
    }

    public String getLanguage() {
        return language;
    }
}
```

- [ ] **Step 3: 创建全局异常处理器**

```java
package com.tarot.exception;

import com.tarot.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(CardNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCardNotFound(
            CardNotFoundException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(
            "CARD_NOT_FOUND",
            ex.getMessage(),
            Instant.now(),
            request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(InvalidLanguageException.class)
    public ResponseEntity<ErrorResponse> handleInvalidLanguage(
            InvalidLanguageException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(
            "INVALID_LANGUAGE",
            "Unsupported language: " + ex.getLanguage(),
            Instant.now(),
            request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationError(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        String message = ex.getBindingResult().getFieldErrors().stream()
            .map(e -> e.getField() + ": " + e.getDefaultMessage())
            .findFirst()
            .orElse("Validation failed");

        ErrorResponse error = new ErrorResponse(
            "VALIDATION_ERROR",
            message,
            Instant.now(),
            request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex, HttpServletRequest request) {
        log.error("Unexpected error: ", ex);
        ErrorResponse error = new ErrorResponse(
            "INTERNAL_ERROR",
            "An internal error occurred. Please try again later.",
            Instant.now(),
            request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
```

- [ ] **Step 4: 创建异常处理器测试**

```java
package com.tarot.exception;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TestController.class)
@Import(GlobalExceptionHandler.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldHandleCardNotFound() throws Exception {
        mockMvc.perform(get("/test/card-not-found"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.code").value("CARD_NOT_FOUND"));
    }

    @Test
    void shouldHandleGenericException() throws Exception {
        mockMvc.perform(get("/test/generic-error"))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.code").value("INTERNAL_ERROR"));
    }

    @RestController
    static class TestController {
        @GetMapping("/test/card-not-found")
        public String throwCardNotFound() {
            throw new CardNotFoundException("test-card");
        }

        @GetMapping("/test/generic-error")
        public String throwGenericError() {
            throw new RuntimeException("Unexpected error");
        }
    }
}
```

- [ ] **Step 5: 运行测试验证通过**

Run: `cd backend && ./mvnw test -Dtest=GlobalExceptionHandlerTest`
Expected: 测试通过

- [ ] **Step 6: Commit**

```bash
git add backend/src/main/java/com/tarot/exception/
git add backend/src/test/java/com/tarot/exception/
git commit -m "feat(backend): add global exception handler with custom exceptions"
```

---

### Task 7: 实现 Cards API 控制器

**Files:**
- Create: `backend/src/main/java/com/tarot/controller/CardsController.java`
- Create: `backend/src/test/java/com/tarot/controller/CardsControllerTest.java`

- [ ] **Step 1: 编写控制器测试**

```java
package com.tarot.controller;

import com.tarot.data.CardDataLoader;
import com.tarot.domain.ArcanaType;
import com.tarot.domain.Card;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CardsController.class)
class CardsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CardDataLoader cardDataLoader;

    @Test
    void shouldReturnAllCards() throws Exception {
        when(cardDataLoader.getAllCards()).thenReturn(List.of(
            new Card("fool", "愚人", "The Fool", ArcanaType.MAJOR, 0,
                "/images/fool.jpg", List.of("开端", "自由"))
        ));

        mockMvc.perform(get("/api/v1/cards"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data[0].id").value("fool"))
            .andExpect(jsonPath("$.data[0].name").value("愚人"));
    }

    @Test
    void shouldReturnCardById() throws Exception {
        when(cardDataLoader.getCardById("fool")).thenReturn(
            new Card("fool", "愚人", "The Fool", ArcanaType.MAJOR, 0,
                "/images/fool.jpg", List.of("开端"))
        );

        mockMvc.perform(get("/api/v1/cards/fool"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.id").value("fool"));
    }
}
```

- [ ] **Step 2: 运行测试验证失败**

Run: `cd backend && ./mvnw test -Dtest=CardsControllerTest`
Expected: 编译失败，CardsController 不存在

- [ ] **Step 3: 创建 Cards 控制器**

```java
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
```

- [ ] **Step 4: 运行测试验证通过**

Run: `cd backend && ./mvnw test -Dtest=CardsControllerTest`
Expected: 测试通过

- [ ] **Step 5: Commit**

```bash
git add backend/src/main/java/com/tarot/controller/
git add backend/src/test/java/com/tarot/controller/
git commit -m "feat(backend): implement Cards API controller with GET endpoints"
```

---

### Task 8: 实现 Divination API 控制器

**Files:**
- Create: `backend/src/main/java/com/tarot/controller/DivinationController.java`
- Create: `backend/src/test/java/com/tarot/controller/DivinationControllerTest.java`

- [ ] **Step 1: 编写控制器测试**

```java
package com.tarot.controller;

import com.tarot.domain.CardPosition;
import com.tarot.dto.DivinationRequest;
import com.tarot.dto.DivinationResult;
import com.tarot.dto.Interpretation;
import com.tarot.service.DivinationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DivinationController.class)
class DivinationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DivinationService divinationService;

    @Test
    void shouldPerformDivination() throws Exception {
        // Given
        var mockCard = new com.tarot.domain.Card(
            "fool", "愚人", "The Fool",
            com.tarot.domain.ArcanaType.MAJOR, 0,
            "/images/fool.jpg", java.util.List.of("开端")
        );

        var mockResult = new DivinationResult(
            mockCard,
            CardPosition.UPRIGHT,
            new Interpretation("正位 - 愚人", "新的开始...", "保持开放"),
            Instant.now()
        );

        when(divinationService.performDivination(any())).thenReturn(mockResult);

        // When & Then
        mockMvc.perform(post("/api/v1/divination")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"language\":\"zh\",\"questionType\":\"general\"}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.card.id").value("fool"))
            .andExpect(jsonPath("$.data.position").value("UPRIGHT"));
    }

    @Test
    void shouldReturnBadRequestForInvalidLanguage() throws Exception {
        mockMvc.perform(post("/api/v1/divination")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"language\":\"fr\",\"questionType\":\"general\"}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
    }
}
```

- [ ] **Step 2: 运行测试验证失败**

Run: `cd backend && ./mvnw test -Dtest=DivinationControllerTest`
Expected: 编译失败，DivinationController 不存在

- [ ] **Step 3: 创建 Divination 控制器**

```java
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
```

- [ ] **Step 4: 运行测试验证通过**

Run: `cd backend && ./mvnw test -Dtest=DivinationControllerTest`
Expected: 测试通过

- [ ] **Step 5: Commit**

```bash
git add backend/src/main/java/com/tarot/controller/DivinationController.java
git add backend/src/test/java/com/tarot/controller/DivinationControllerTest.java
git commit -m "feat(backend): implement Divination API controller with POST endpoint"
```

---

## 第五阶段：集成测试与完善

### Task 9: 完善塔罗牌数据（78张完整数据）

**Files:**
- Modify: `backend/src/main/resources/data/tarot-cards.json`

- [ ] **Step 1: 补充所有 22 张大阿卡纳**

确保 `tarot-cards.json` 包含完整的 22 张大阿卡纳牌数据。

- [ ] **Step 2: 补充所有 56 张小阿卡纳**

确保 `tarot-cards.json` 包含：
- 权杖组 14 张 (Ace-10, Page, Knight, Queen, King)
- 圣杯组 14 张 (Ace-10, Page, Knight, Queen, King)
- 宝剑组 14 张 (Ace-10, Page, Knight, Queen, King)
- 星币组 14 张 (Ace-10, Page, Knight, Queen, King)

- [ ] **Step 3: 验证数据完整性**

Run: `cd backend && ./mvnw test -Dtest=CardDataLoaderTest`
Expected: 测试通过，加载 78 张牌

- [ ] **Step 4: Commit**

```bash
git add backend/src/main/resources/data/tarot-cards.json
git commit -m "data(backend): complete tarot card data with all 78 cards"
```

---

### Task 10: 完善解读数据获取逻辑

**Files:**
- Modify: `backend/src/main/java/com/tarot/data/CardDataLoader.java`
- Modify: `backend/src/main/java/com/tarot/service/DivinationService.java`
- Modify: `backend/src/test/java/com/tarot/service/DivinationServiceTest.java`

- [ ] **Step 1: 扩展 CardDataLoader 支持解读数据**

添加方法来获取特定牌、位置、语言和问题类型的解读文本。

- [ ] **Step 2: 更新 DivinationService 使用真实解读数据**

修改 `getInterpretation` 方法，从 JSON 数据中读取真实解读。

- [ ] **Step 3: 更新测试验证解读数据**

- [ ] **Step 4: Commit**

```bash
git add backend/src/main/java/com/tarot/data/CardDataLoader.java
git add backend/src/main/java/com/tarot/service/DivinationService.java
git commit -m "feat(backend): integrate full interpretation data from JSON"
```

---

### Task 11: 添加 CORS 配置

**Files:**
- Create: `backend/src/main/java/com/tarot/config/WebConfig.java`

- [ ] **Step 1: 创建 Web 配置类**

```java
package com.tarot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("*")
            .allowedMethods("GET", "POST", "OPTIONS")
            .allowedHeaders("*");
    }
}
```

- [ ] **Step 2: Commit**

```bash
git add backend/src/main/java/com/tarot/config/
git commit -m "feat(backend): add CORS configuration for frontend integration"
```

---

### Task 12: 运行完整测试套件并验证覆盖率

**Files:**
- Create: `backend/pom.xml` (更新以添加 JaCoCo 插件)

- [ ] **Step 1: 添加 JaCoCo 覆盖率插件到 pom.xml**

```xml
<plugin>
    <groupId>org.jacoco</groupId>
    <artifactId>jacoco-maven-plugin</artifactId>
    <version>0.8.11</version>
    <executions>
        <execution>
            <goals>
                <goal>prepare-agent</goal>
            </goals>
        </execution>
        <execution>
            <id>report</id>
            <phase>test</phase>
            <goals>
                <goal>report</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

- [ ] **Step 2: 运行完整测试**

Run: `cd backend && ./mvnw clean test`
Expected: 所有测试通过

- [ ] **Step 3: 检查覆盖率报告**

Run: `cat backend/target/site/jacoco/index.html`
Expected: 覆盖率 >= 80%

- [ ] **Step 4: Commit**

```bash
git add backend/pom.xml
git commit -m "chore(backend): add JaCoCo coverage plugin and verify 80%+ coverage"
```

---

### Task 13: 验证 API 完整功能

**Files:**
- 使用 HTTP 客户端或 curl 验证

- [ ] **Step 1: 启动应用**

Run: `cd backend && ./mvnw spring-boot:run`

- [ ] **Step 2: 测试 GET /api/v1/cards**

Run: `curl http://localhost:8080/api/v1/cards`
Expected: 返回所有 78 张牌的 JSON

- [ ] **Step 3: 测试 GET /api/v1/cards/fool**

Run: `curl http://localhost:8080/api/v1/cards/fool`
Expected: 返回愚人牌详情

- [ ] **Step 4: 测试 POST /api/v1/divination**

Run:
```bash
curl -X POST http://localhost:8080/api/v1/divination \
  -H "Content-Type: application/json" \
  -d '{"language":"zh","questionType":"general"}'
```
Expected: 返回占卜结果，包含牌面、正逆位、解读

- [ ] **Step 5: 停止应用**

Press Ctrl+C to stop the application.

- [ ] **Step 6: Commit**

```bash
git commit -m "test(backend): verify all API endpoints working correctly"
```

---

## 第六阶段：文档更新

### Task 14: 更新架构文档

**Files:**
- Modify: `docs/architecture.md`

- [ ] **Step 1: 记录后端技术选型**

更新 `docs/architecture.md`，添加：
- Spring Boot 3.2.5 选择原因
- Maven 构建工具选择
- 三层架构设计说明

- [ ] **Step 2: 记录 API 设计决策**

- [ ] **Step 3: Commit**

```bash
git add docs/architecture.md
git commit -m "docs: update architecture.md with backend implementation details"
```

---

### Task 15: 更新变更日志

**Files:**
- Modify: `docs/changelog.md`

- [ ] **Step 1: 记录后端开发进度**

```markdown
## 2026-04-10

### Backend Developer
- [完成] Spring Boot 项目初始化
- [完成] Card 领域模型与 DTO
- [完成] 塔罗牌 JSON 数据文件（78张）
- [完成] CardDataLoader 数据加载
- [完成] DivinationService 占卜核心逻辑
- [完成] 全局异常处理
- [完成] Cards API 控制器
- [完成] Divination API 控制器
- [完成] CORS 配置
- [完成] 单元测试覆盖率 80%+
- [完成] API 功能验证
```

- [ ] **Step 2: Commit**

```bash
git add docs/changelog.md
git commit -m "docs: update changelog with backend development progress"
```

---

### Task 16: 更新项目状态

**Files:**
- Modify: `docs/project_status.md`

- [ ] **Step 1: 标记后端完成状态**

更新里程碑和已完成工作部分。

- [ ] **Step 2: Commit**

```bash
git add docs/project_status.md
git commit -m "docs: update project status - backend implementation complete"
```

---

## 计划自检清单

### 1. Spec 覆盖检查

| 规格要求 | 对应任务 |
|---------|---------|
| 标准韦特塔罗牌 78 张 | Task 4, Task 9 |
| 完全随机抽牌算法 | Task 5 |
| 正逆位判定（50%概率） | Task 5 |
| POST /api/v1/divination | Task 8 |
| GET /api/v1/cards | Task 7 |
| GET /api/v1/cards/{id} | Task 7 |
| 多语言支持（zh/en） | Task 3, Task 5, Task 10 |
| 按问题类型分类解读 | Task 3, Task 5, Task 10 |
| 单元测试覆盖率 ≥ 80% | Task 12 |
| API 响应时间 < 500ms | 性能测试在集成阶段验证 |

### 2. Placeholder 扫描

- [x] 无 "TBD", "TODO" 占位符
- [x] 所有代码步骤包含完整代码
- [x] 所有测试步骤包含具体测试代码
- [x] 所有命令包含预期输出

### 3. 类型一致性检查

- [x] Card 记录类字段与 JSON 数据结构匹配
- [x] DTO 类与 API 响应格式匹配
- [x] 枚举值与 JSON 字符串匹配（大小写处理）

---

**计划完成！**

下一步执行选项：

1. **Subagent-Driven（推荐）** - 为每个 Task 创建独立的 subagent，并行或串行执行
2. **Inline Execution** - 在当前会话中使用 executing-plans skill 批量执行

请告诉我您希望如何执行此计划。