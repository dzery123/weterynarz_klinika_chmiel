package vet_clinic.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Visit {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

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
        return String.format("%s | %s | %s | %.2f zł", date.format(DATE_FORMAT), animal.getName(), description, price);
    }
}
