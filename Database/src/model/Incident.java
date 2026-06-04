package model;

import java.time.LocalDateTime;

public class Incident {

    private int id;
    private int staffId;
    private int sessionId;
    private String incidentType;
    private String severity;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;

    public Incident() {}

    public Incident(int id, int staffId, int sessionId, String incidentType,
                    String severity, String description, String status) {
        this.id = id;
        this.staffId = staffId;
        this.sessionId = sessionId;
        this.incidentType = incidentType;
        this.severity = severity;
        this.description = description;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }

    public int getSessionId() { return sessionId; }
    public void setSessionId(int sessionId) { this.sessionId = sessionId; }

    public String getIncidentType() { return incidentType; }
    public void setIncidentType(String incidentType) { this.incidentType = incidentType; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    @Override
    public String toString() {
        return "Incident{id=" + id + ", type=" + incidentType + 
               ", severity=" + severity + ", status=" + status + "}";
    }
}