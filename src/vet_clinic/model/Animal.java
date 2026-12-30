package vet_clinic.model;

import vet_clinic.enums.AnimalSpecies;
import vet_clinic.enums.AnimalStatus;
import java.util.ArrayList;
import java.util.List;

public class Animal {

    private String name;
    private AnimalSpecies species;
    private AnimalStatus status;
    private List<Payment> payments;

    public Animal(String name, AnimalSpecies species) {
        this.name = name;
        this.species = species;
        this.status = AnimalStatus.ADMITTED;
        this.payments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public AnimalSpecies getSpecies() {
        return species;
    }

    public AnimalStatus getStatus() {
        return status;
    }

    public void setStatus(AnimalStatus status) {
        this.status = status;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    @Override
    public String toString() {
        return name + " (" + species + ") - " + status;
    }
}
