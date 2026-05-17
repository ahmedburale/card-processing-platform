package dev.portfolio.creditcard.card.transaction;

import dev.portfolio.creditcard.card.api.Dtos;
import dev.portfolio.creditcard.card.card.CardAccount;
import dev.portfolio.creditcard.card.card.CardAccountRepository;
import dev.portfolio.creditcard.card.card.CardAccountService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AuthorizationServiceTest {
    @Test
    void approvedTransactionReducesAvailableCredit() {
        UUID cardId = UUID.randomUUID();
        CardAccount card = new CardAccount("C1", "Ada Lovelace", new BigDecimal("100.00"), "411111******1234", UUID.randomUUID().toString());

        CardAccountRepository cardRepository = mock(CardAccountRepository.class);
        CardTransactionRepository transactionRepository = mock(CardTransactionRepository.class);
        CardAccountService cardService = mock(CardAccountService.class);

        when(cardService.getRequired(cardId)).thenReturn(card);
        when(cardRepository.save(card)).thenReturn(card);
        when(transactionRepository.save(any(CardTransaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AuthorizationService service = new AuthorizationService(cardService, cardRepository, transactionRepository);
        var response = service.authorize(new Dtos.AuthorizationRequest(cardId, "Hopkins Grocery", new BigDecimal("25.00"), "USD"));

        assertThat(response.decision()).isEqualTo("APPROVED");
        assertThat(response.remainingAvailableCredit()).isEqualByComparingTo("75.00");
        verify(cardRepository).save(card);
    }
}
