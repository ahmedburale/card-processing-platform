package dev.portfolio.creditcard.card.transaction;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "card_transactions", schema = "cards",
       indexes = @Index(name = "idx_tx_card_created", columnList = "cardAccountId,createdAt"))
public class CardTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID cardAccountId;

    @Column(nullable = false, length = 160)
    private String merchantName;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false, length = 20)
    private String decision;

    @Column(nullable = false, length = 220)
    private String decisionReason;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected CardTransaction() {}

    public CardTransaction(UUID cardAccountId, String merchantName, BigDecimal amount, String currency, String decision, String decisionReason) {
        this.cardAccountId = cardAccountId;
        this.merchantName = merchantName;
        this.amount = amount;
        this.currency = currency;
        this.decision = decision;
        this.decisionReason = decisionReason;
    }

    public UUID getId() { return id; }
    public UUID getCardAccountId() { return cardAccountId; }
    public String getMerchantName() { return merchantName; }
    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getDecision() { return decision; }
    public String getDecisionReason() { return decisionReason; }
    public Instant getCreatedAt() { return createdAt; }
}
