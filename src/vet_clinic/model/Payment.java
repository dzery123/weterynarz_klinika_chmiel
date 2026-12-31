package vet_clinic.model;

import vet_clinic.enums.PaymentType;

public class Payment {

    private double amount;
    private PaymentType type;

    public Payment(double amount) {
        this.amount = amount;
        this.type = PaymentType.CASH;
    }

    public Payment(double amount, PaymentType type) {
        this.amount = amount;
        this.type = type;
    }

    @Override
    public String toString() {
        return String.format("%.2f zł | %s", amount, type);
    }
}
