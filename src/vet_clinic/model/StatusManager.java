package vet_clinic.model;

import vet_clinic.enums.AnimalStatus;

public class StatusManager {
    public static void changeStatus(Animal animal, AnimalStatus status) {
        animal.setStatus(status);
    }
}
