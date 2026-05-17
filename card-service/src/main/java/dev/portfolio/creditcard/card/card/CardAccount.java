package dev.portfolio.creditcard.card.card;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "card_accounts", schema = "cards", indexes = @Index(name = "idx_card_customer", columnList = "customerId"))
public class CardAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 80)
    private String customerId;

    @Column(nullable = false, length = 120)
    private String cardholderName;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal creditLimit;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal availableCredit;

    @Column(nullable = false, length = 24)
    private String maskedPan;

    @Column(nullable = false, length = 80, unique = true)
    private String cardToken;

    @Column(nullable = false, length = 20)
    private String status = "ACTIVE";

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected CardAccount() {}

    public CardAccount(String customerId, String cardholderName, BigDecimal creditLimit, String maskedPan, String cardToken) {
        this.customerId = customerId;
        this.cardholderName = cardholderName;
        this.creditLimit = creditLimit;
        this.availableCredit = creditLimit;
        this.maskedPan = maskedPan;
        this.cardToken = cardToken;
    }

    public UUID getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getCardholderName() { return cardholderName; }
    public BigDecimal getCreditLimit() { return creditLimit; }
    public BigDecimal getAvailableCredit() { return availableCredit; }
    public String getMaskedPan() { return maskedPan; }
    public String getCardToken() { return cardToken; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }

    public boolean isActive() { return "ACTIVE".equals(status); }

    public void reserve(BigDecimal amount) {
        if (availableCredit.compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient available credit");
        }
        availableCredit = availableCredit.subtract(amount);
    }
}
