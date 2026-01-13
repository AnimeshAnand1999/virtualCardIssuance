package com.example.cardIssuance.repository;

import com.example.cardIssuance.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card, Long> {
}

