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
