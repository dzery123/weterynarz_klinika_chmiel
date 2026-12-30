package vet_clinic.model;

import java.util.ArrayList;
import java.util.List;

public class VetClinic {
    private List<Animal> patients = new ArrayList<>();
    private List<Visit> visits = new ArrayList<>();

    public void addAnimal(Animal animal) {
        patients.add(animal);
    }

    public void removeAnimal(Animal animal) {
        patients.remove(animal);
    }

    public Animal findByName(String name) {
        for (Animal animal : patients) {
            if (animal.getName().equalsIgnoreCase(name)) {
                return animal;
            }
        }
        return null;
    }

    public void addVisit(Visit visit) {
        visits.add(visit);
    }

    public void addPayment(Animal animal, Payment payment) {
        animal.addPayment(payment);
    }

    public void showPatients() {
        patients.forEach(animal ->
                System.out.println(animal.getName() + " (" + animal.getSpecies() + ", status: " + animal.getStatus() + ")")
        );
    }

    public void showVisits() {
        visits.forEach(System.out::println);
    }
}
