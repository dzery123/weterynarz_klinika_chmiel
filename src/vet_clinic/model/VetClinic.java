package vet_clinic.model;

import java.util.ArrayList;
import java.util.List;

public class VetClinic {
    private List<Animal> patients = new ArrayList<>();
    private List<Visit> visits = new ArrayList<>();
    private List<Client> clients = new ArrayList<>();
    private List<Vet> vets = new ArrayList<>();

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

    public void addClient(Client client) {
        clients.add(client);
    }

    public void addVet(Vet vet) {
        vets.add(vet);
    }

    public Client findClientById(int id) {
        for (Client client : clients) {
            if (client.getId() == id) {
                return client;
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
        patients.forEach(System.out::println);
    }

    public void showClients() {
        showPeople(clients);
    }

    public void showVets() {
        showPeople(vets);
    }

    // Jedna metoda dla klientów i weterynarzy - działa dzięki wspólnej klasie Person
    private void showPeople(List<? extends Person> people) {
        people.forEach(System.out::println);
    }

    public void showVisits() {
        visits.forEach(System.out::println);
    }
}
