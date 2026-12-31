package vet_clinic.model;

public class Client extends Person {

    private final String phoneNumber;

    public Client(String firstName, String lastName, String phoneNumber) {
        super(firstName, lastName);
        this.phoneNumber = phoneNumber;
    }

    @Override
    protected String getDetails() {
        return "tel. " + phoneNumber;
    }
}
