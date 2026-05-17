package dev.portfolio.creditcard.card.incident;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface IncidentLogRepository extends MongoRepository<IncidentLog, String> {
    List<IncidentLog> findTop25ByOrderByCreatedAtDesc();
}
