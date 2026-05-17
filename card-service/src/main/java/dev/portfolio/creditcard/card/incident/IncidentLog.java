package dev.portfolio.creditcard.card.incident;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("incident_logs")
public class IncidentLog {
    @Id
    private String id;
    private String severity;
    private String summary;
    private String rootCause;
    private String resolution;
    private Instant createdAt = Instant.now();

    public IncidentLog() {}

    public IncidentLog(String severity, String summary, String rootCause, String resolution) {
        this.severity = severity;
        this.summary = summary;
        this.rootCause = rootCause;
        this.resolution = resolution;
    }

    public String getId() { return id; }
    public String getSeverity() { return severity; }
    public String getSummary() { return summary; }
    public String getRootCause() { return rootCause; }
    public String getResolution() { return resolution; }
    public Instant getCreatedAt() { return createdAt; }
}
