package com.example.cardIssuance.controller;

import com.example.cardIssuance.dto.CardResponse;
import com.example.cardIssuance.dto.CreateCardRequest;
import com.example.cardIssuance.dto.SpendRequest;
import com.example.cardIssuance.entity.Card;
import com.example.cardIssuance.service.CardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/cards")
public class CardController {

    private final CardService service;

    public CardController(CardService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CardResponse> create(@RequestBody CreateCardRequest request) {
        Card card = service.createCard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(card));
    }

    @PostMapping("/{id}/spend")
    public ResponseEntity<Map<String, Object>> spend(
            @PathVariable Long id,
            @RequestBody SpendRequest request) {

        Card card = service.spend(id, request.getAmount());

        return ResponseEntity.ok(Map.of(
                "id", card.getId(),
                "remainingBalance", card.getBalance()
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CardResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(service.getCard(id)));
    }

    private CardResponse toResponse(Card card) {
        CardResponse response = new CardResponse();
        response.setId(card.getId());
        response.setCardholderName(card.getCardholderName());
        response.setBalance(card.getBalance());
        response.setCreatedAt(card.getCreatedAt());
        return response;
    }
}

