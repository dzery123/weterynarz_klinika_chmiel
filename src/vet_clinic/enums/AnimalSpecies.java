package vet_clinic.enums;

public enum AnimalSpecies {
    DOG("Pies"),
    CAT("Kot"),
    HAMSTER("Chomik"),
    PARROT("Papuga");

    private final String label;

    AnimalSpecies(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
