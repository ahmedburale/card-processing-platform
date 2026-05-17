package dev.portfolio.creditcard.card.card;

import dev.portfolio.creditcard.card.api.Dtos;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;
import java.util.UUID;

@Service
public class CardAccountService {
    private final CardAccountRepository cards;
    private final SecureRandom random = new SecureRandom();

    public CardAccountService(CardAccountRepository cards) {
        this.cards = cards;
    }

    @CacheEvict(value = "cards", allEntries = true)
    public Dtos.CardResponse create(Dtos.CreateCardRequest request) {
        BigDecimal limit = request.creditLimit().setScale(2);
        String last4 = "%04d".formatted(random.nextInt(10_000));
        String token = UUID.randomUUID().toString();
        CardAccount account = cards.save(new CardAccount(
                request.customerId(),
                request.cardholderName(),
                limit,
                "411111******" + last4,
                token));
        return toResponse(account);
    }

    @Cacheable(value = "cards", key = "'all'")
    public List<Dtos.CardResponse> findAll() {
        return cards.findAll().stream().map(this::toResponse).toList();
    }

    public CardAccount getRequired(UUID id) {
        return cards.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Card account not found"));
    }

    public Dtos.CardResponse toResponse(CardAccount account) {
        return new Dtos.CardResponse(
                account.getId(), account.getCustomerId(), account.getCardholderName(),
                account.getCreditLimit(), account.getAvailableCredit(), account.getMaskedPan(),
                account.getStatus(), account.getCreatedAt());
    }
}
