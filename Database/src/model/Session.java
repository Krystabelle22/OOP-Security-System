package model;

import java.time.LocalDateTime;

public class Session {

    private int id;
    private int staffId;
    private LocalDateTime loginTime;
    private LocalDateTime logoutTime;
    private String ipAddress;
    private String status;

    public Session() {}

    public Session(int id, int staffId, String ipAddress, String status) {
        this.id = id;
        this.staffId = staffId;
        this.ipAddress = ipAddress;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }

    public LocalDateTime getLoginTime() { return loginTime; }
    public void setLoginTime(LocalDateTime loginTime) { this.loginTime = loginTime; }

    public LocalDateTime getLogoutTime() { return logoutTime; }
    public void setLogoutTime(LocalDateTime logoutTime) { this.logoutTime = logoutTime; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Session{id=" + id + ", staffId=" + staffId + 
               ", status=" + status + ", loginTime=" + loginTime + "}";
    }
}