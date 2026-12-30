package vet_clinic.model;

public class Vet {

    private String firstName;
    private String lastName;
    private String specialization;

    public Vet(String firstName, String lastName, String specialization) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
    }

    public String getFullInfo() {
        return firstName + " " + lastName + " (" + specialization + ")";
    }
}
