package com.example.cardIssuance.exceptions;


public class CardNotFoundException extends RuntimeException {
    public CardNotFoundException(Long id) {
        super("Card not found: " + id);
    }
}