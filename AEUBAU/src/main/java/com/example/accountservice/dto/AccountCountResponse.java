package com.example.accountservice.dto;

public class AccountCountResponse {

    private long visaCount;
    private long mastercardCount;
    private long total;

    public AccountCountResponse(long visaCount, long mastercardCount) {
        this.visaCount = visaCount;
        this.mastercardCount = mastercardCount;
        this.total = visaCount + mastercardCount;
    }

    public long getVisaCount() { return visaCount; }
    public long getMastercardCount() { return mastercardCount; }
    public long getTotal() { return total; }
}
