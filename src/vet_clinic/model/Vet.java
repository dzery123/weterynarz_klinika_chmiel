package vet_clinic.model;

public class Vet extends Person {

    private final String specialization;

    public Vet(String firstName, String lastName, String specialization) {
        super(firstName, lastName);
        this.specialization = specialization;
    }

    @Override
    protected String getDetails() {
        return "specjalizacja: " + specialization;
    }
}
