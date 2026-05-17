package dev.portfolio.creditcard.card.card;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CardAccountRepository extends JpaRepository<CardAccount, UUID> {
    List<CardAccount> findByCustomerId(String customerId);
}
