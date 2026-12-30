package vet_clinic.enums;

public enum AnimalStatus {
    ADMITTED("Przyjęty"),
    IN_TREATMENT("W trakcie leczenia"),
    DISCHARGED("Wypisany"),
    IN_SURGERY("W zabiegu");

    private final String label;

    AnimalStatus(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
