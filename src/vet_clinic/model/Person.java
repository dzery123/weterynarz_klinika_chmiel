package vet_clinic.model;

public abstract class Person {

    private static int nextId = 1;

    private final int id;
    private final String firstName;
    private final String lastName;

    protected Person(String firstName, String lastName) {
        this.id = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Każda klasa potomna sama decyduje, co o sobie wypisać
    protected abstract String getDetails();

    @Override
    public String toString() {
        return "[" + id + "] " + getFullName() + " - " + getDetails();
    }
}
