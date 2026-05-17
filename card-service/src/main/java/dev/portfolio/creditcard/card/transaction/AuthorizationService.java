package dev.portfolio.creditcard.card.transaction;

import dev.portfolio.creditcard.card.api.Dtos;
import dev.portfolio.creditcard.card.card.CardAccount;
import dev.portfolio.creditcard.card.card.CardAccountRepository;
import dev.portfolio.creditcard.card.card.CardAccountService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthorizationService {
    private final CardAccountService cardService;
    private final CardAccountRepository cardRepository;
    private final CardTransactionRepository transactions;

    public AuthorizationService(CardAccountService cardService, CardAccountRepository cardRepository, CardTransactionRepository transactions) {
        this.cardService = cardService;
        this.cardRepository = cardRepository;
        this.transactions = transactions;
    }

    @Transactional
    @CacheEvict(value = "cards", allEntries = true)
    public Dtos.AuthorizationResponse authorize(Dtos.AuthorizationRequest request) {
        CardAccount card = cardService.getRequired(request.cardId());
        String decision = "APPROVED";
        String reason = "Approved";

        if (!card.isActive()) {
            decision = "DECLINED";
            reason = "Card is not active";
        } else if (card.getAvailableCredit().compareTo(request.amount()) < 0) {
            decision = "DECLINED";
            reason = "Insufficient available credit";
        } else {
            card.reserve(request.amount());
            cardRepository.save(card);
        }

        CardTransaction tx = transactions.save(new CardTransaction(
                card.getId(),
                request.merchantName(),
                request.amount(),
                request.currency().toUpperCase(),
                decision,
                reason));

        return new Dtos.AuthorizationResponse(tx.getId(), decision, reason, card.getAvailableCredit());
    }
}
