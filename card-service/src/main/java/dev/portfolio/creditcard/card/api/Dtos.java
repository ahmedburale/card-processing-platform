package dev.portfolio.creditcard.card.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public final class Dtos {
    private Dtos() {}

    public record CreateCardRequest(
            @NotBlank @Size(max = 80) String customerId,
            @NotBlank @Size(max = 120) String cardholderName,
            @NotNull @DecimalMin("1.00") BigDecimal creditLimit) {}

    public record CardResponse(
            UUID id, String customerId, String cardholderName, BigDecimal creditLimit,
            BigDecimal availableCredit, String maskedPan, String status, Instant createdAt) {}

    public record AuthorizationRequest(
            @NotNull UUID cardId,
            @NotBlank @Size(max = 160) String merchantName,
            @NotNull @DecimalMin("0.01") BigDecimal amount,
            @NotBlank @Size(min = 3, max = 3) String currency) {}

    public record AuthorizationResponse(
            UUID transactionId, String decision, String reason, BigDecimal remainingAvailableCredit) {}

    public record TransactionResponse(
            UUID id, UUID cardAccountId, String merchantName, BigDecimal amount,
            String currency, String decision, String decisionReason, Instant createdAt) {}

    public record IncidentRequest(
            @NotBlank String severity,
            @NotBlank @Size(max = 240) String summary,
            @NotBlank @Size(max = 2000) String rootCause,
            @NotBlank @Size(max = 2000) String resolution) {}
}
