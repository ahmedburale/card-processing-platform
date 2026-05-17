package dev.portfolio.creditcard.card.api;

import dev.portfolio.creditcard.card.incident.IncidentLog;
import dev.portfolio.creditcard.card.incident.IncidentLogRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/incidents")
public class IncidentController {
    private final IncidentLogRepository repository;

    public IncidentController(IncidentLogRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IncidentLog create(@Valid @RequestBody Dtos.IncidentRequest request) {
        return repository.save(new IncidentLog(request.severity(), request.summary(), request.rootCause(), request.resolution()));
    }

    @GetMapping
    public List<IncidentLog> latest() {
        return repository.findTop25ByOrderByCreatedAtDesc();
    }
}
