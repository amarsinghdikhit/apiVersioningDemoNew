package com.amar.apiversioning.dtos;

public class PayResponseV1 {

    private float amount;
    private String currency;
    private String paymentMenthod;
    private String versioninnMethod;

    public PayResponseV1(float amount, String currency, String paymentMenthod, String versioninnMethod) {
        this.amount = amount;
        this.currency = currency;
        this.paymentMenthod = paymentMenthod;
        this.versioninnMethod = versioninnMethod;
    }

    public String getVersioninnMethod() {
        return versioninnMethod;
    }

    public float getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getPaymentMenthod() {
        return paymentMenthod;
    }
}
