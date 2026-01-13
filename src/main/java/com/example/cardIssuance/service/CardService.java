package com.example.cardIssuance.service;

import com.example.cardIssuance.dto.CreateCardRequest;
import com.example.cardIssuance.entity.Card;
import com.example.cardIssuance.exceptions.CardNotFoundException;
import com.example.cardIssuance.exceptions.InsufficientBalanceException;
import com.example.cardIssuance.repository.CardRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CardService {

    private final CardRepository repository;

    public CardService(CardRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Card createCard(CreateCardRequest request) {
        Card card = new Card();
        card.setCardholderName(request.getCardholderName());
        card.setBalance(request.getInitialBalance());
        return repository.save(card);
    }

    @Transactional
    public Card spend(Long cardId, BigDecimal amount) {
        Card card = repository.findById(cardId)
                .orElseThrow(() -> new CardNotFoundException(cardId));

        if (card.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException();
        }

        card.setBalance(card.getBalance().subtract(amount));
        return repository.save(card);
    }

    public Card getCard(Long cardId) {
        return repository.findById(cardId)
                .orElseThrow(() -> new CardNotFoundException(cardId));
    }
}

