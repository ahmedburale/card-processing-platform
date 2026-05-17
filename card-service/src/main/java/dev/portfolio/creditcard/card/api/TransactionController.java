package dev.portfolio.creditcard.card.api;

import dev.portfolio.creditcard.card.transaction.CardTransactionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {
    private final CardTransactionRepository repository;

    public TransactionController(CardTransactionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/card/{cardId}")
    public List<Dtos.TransactionResponse> byCard(@PathVariable UUID cardId) {
        return repository.findTop50ByCardAccountIdOrderByCreatedAtDesc(cardId).stream()
                .map(tx -> new Dtos.TransactionResponse(tx.getId(), tx.getCardAccountId(), tx.getMerchantName(),
                        tx.getAmount(), tx.getCurrency(), tx.getDecision(), tx.getDecisionReason(), tx.getCreatedAt()))
                .toList();
    }
}
