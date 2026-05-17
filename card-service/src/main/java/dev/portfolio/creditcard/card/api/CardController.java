package dev.portfolio.creditcard.card.api;

import dev.portfolio.creditcard.card.card.CardAccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cards")
public class CardController {
    private final CardAccountService service;

    public CardController(CardAccountService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dtos.CardResponse create(@Valid @RequestBody Dtos.CreateCardRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<Dtos.CardResponse> findAll() {
        return service.findAll();
    }
}
