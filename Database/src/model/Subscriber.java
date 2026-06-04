package model;

import java.time.LocalDateTime;

public class Subscriber {

    private int id;
    private String fullName;
    private String phoneNumber;
    private String idNumber;
    private String accountType;
    private boolean isHighValue;
    private boolean mpesaLinked;
    private LocalDateTime createdAt;
    private int previousOwnerId;

    public Subscriber() {}

    public Subscriber(int id, String fullName, String phoneNumber, String idNumber,
                      String accountType, boolean isHighValue, boolean mpesaLinked) {
        this.id = id;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.idNumber = idNumber;
        this.accountType = accountType;
        this.isHighValue = isHighValue;
        this.mpesaLinked = mpesaLinked;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public boolean isHighValue() { return isHighValue; }
    public void setHighValue(boolean highValue) { isHighValue = highValue; }

    public boolean isMpesaLinked() { return mpesaLinked; }
    public void setMpesaLinked(boolean mpesaLinked) { this.mpesaLinked = mpesaLinked; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public int getPreviousOwnerId() { return previousOwnerId; }
    public void setPreviousOwnerId(int previousOwnerId) { this.previousOwnerId = previousOwnerId; }

    @Override
    public String toString() {
        return "Subscriber{id=" + id + ", fullName=" + fullName + 
               ", phoneNumber=" + phoneNumber + ", accountType=" + accountType + "}";
    }
}