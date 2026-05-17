package dev.portfolio.creditcard.card.api;

import dev.portfolio.creditcard.card.transaction.AuthorizationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/authorizations")
public class AuthorizationController {
    private final AuthorizationService service;

    public AuthorizationController(AuthorizationService service) {
        this.service = service;
    }

    @PostMapping
    public Dtos.AuthorizationResponse authorize(@Valid @RequestBody Dtos.AuthorizationRequest request) {
        return service.authorize(request);
    }
}
