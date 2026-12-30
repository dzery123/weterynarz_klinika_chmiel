package vet_clinic.model;

import java.time.LocalDate;

public class Visit {
    private Animal animal;
    private LocalDate date;
    private String description;
    private double price;

    public Visit(LocalDate date, String description, Animal animal, double price) {
        this.date = date;
        this.description = description;
        this.animal = animal;
        this.price = price;
    }

    @Override
    public String toString() {
        return date + " - " + animal.getName() + ": " + description + " usluga kosztowała: " + price;
    }
}
