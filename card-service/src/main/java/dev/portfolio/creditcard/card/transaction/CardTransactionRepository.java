package dev.portfolio.creditcard.card.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CardTransactionRepository extends JpaRepository<CardTransaction, UUID> {
    List<CardTransaction> findTop50ByCardAccountIdOrderByCreatedAtDesc(UUID cardAccountId);
}
