package vet_clinic.enums;

public enum PaymentType {
    CASH("Gotówka"),
    BLIK("BLIK"),
    CARD("Karta");

    private final String label;

    PaymentType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
