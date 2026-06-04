package model;

import java.time.LocalDateTime;

public class AccessLog {

    private int id;
    private int staffId;
    private int subscriberId;
    private int sessionId;
    private String action;
    private LocalDateTime accessedAt;

    public AccessLog() {}

    public AccessLog(int id, int staffId, int subscriberId, 
                     int sessionId, String action) {
        this.id = id;
        this.staffId = staffId;
        this.subscriberId = subscriberId;
        this.sessionId = sessionId;
        this.action = action;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }

    public int getSubscriberId() { return subscriberId; }
    public void setSubscriberId(int subscriberId) { this.subscriberId = subscriberId; }

    public int getSessionId() { return sessionId; }
    public void setSessionId(int sessionId) { this.sessionId = sessionId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public LocalDateTime getAccessedAt() { return accessedAt; }
    public void setAccessedAt(LocalDateTime accessedAt) { this.accessedAt = accessedAt; }

    @Override
    public String toString() {
        return "AccessLog{id=" + id + ", staffId=" + staffId + 
               ", subscriberId=" + subscriberId + ", action=" + action + "}";
    }
}