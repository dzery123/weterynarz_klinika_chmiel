package vet_clinic.app;

import vet_clinic.enums.AnimalSpecies;
import vet_clinic.enums.AnimalStatus;
import vet_clinic.enums.PaymentType;
import vet_clinic.model.*;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String SEPARATOR = "=".repeat(40);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VetClinic clinic = new VetClinic();

        initializeData(clinic);

        boolean running = true;

        while (running) {
            showMenu();
            System.out.print("Wybierz opcję: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    printHeader("NOWY ZWIERZAK");
                    System.out.print("Podaj imię zwierzaka: ");
                    String name = scanner.nextLine();

                    AnimalSpecies species = null;
                    while (species == null) {
                        System.out.println("Wybierz gatunek:");
                        System.out.println("[1] Pies");
                        System.out.println("[2] Chomik");
                        System.out.println("[3] Kot");
                        System.out.println("[4] Papuga");
                        System.out.print("Twój wybór: ");

                        String input = scanner.nextLine();
                        switch (input) {
                            case "1" -> species = AnimalSpecies.DOG;
                            case "2" -> species = AnimalSpecies.HAMSTER;
                            case "3" -> species = AnimalSpecies.CAT;
                            case "4" -> species = AnimalSpecies.PARROT;
                            default -> System.out.println("Nieprawidłowa opcja, spróbuj ponownie.");
                        }
                    }

                    Client owner = chooseOwner(scanner, clinic);
                    Animal newAnimal = new Animal(name, species, owner);
                    clinic.addAnimal(newAnimal);
                    System.out.println("Dodano zwierzaka: " + newAnimal);
                    break;

                case "2":
                    printHeader("LISTA PACJENTÓW");
                    clinic.showPatients();
                    break;

                case "3":
                    printHeader("USUWANIE ZWIERZAKA");
                    System.out.print("Podaj imię zwierzaka do usunięcia: ");
                    String nameToRemove = scanner.nextLine();
                    Animal animalToRemove = clinic.findByName(nameToRemove);
                    if (animalToRemove != null) {
                        clinic.removeAnimal(animalToRemove);
                        System.out.println("Usunięto zwierzaka: " + animalToRemove.getName());
                    } else {
                        System.out.println("Nie znaleziono zwierzaka o imieniu: " + nameToRemove);
                    }
                    break;

                case "4":
                    printHeader("ZMIANA STATUSU");
                    System.out.print("Podaj imię zwierzaka do zmiany statusu: ");
                    String nameForStatus = scanner.nextLine();
                    Animal animalForStatus = clinic.findByName(nameForStatus);
                    if (animalForStatus != null) {
                        System.out.println("Wybierz nowy status:");
                        System.out.println("[1] Przyjęty");
                        System.out.println("[2] W trakcie leczenia");
                        System.out.println("[3] W zabiegu");
                        System.out.println("[4] Wypisany");
                        System.out.print("Twój wybór: ");
                        String statusInput = scanner.nextLine();
                        AnimalStatus status = switch (statusInput) {
                            case "1" -> AnimalStatus.ADMITTED;
                            case "2" -> AnimalStatus.IN_TREATMENT;
                            case "3" -> AnimalStatus.IN_SURGERY;
                            case "4" -> AnimalStatus.DISCHARGED;
                            default -> {
                                System.out.println("Nieprawidłowa opcja. Status nie zmieniony.");
                                yield null;
                            }
                        };
                        if (status != null) {
                            StatusManager.changeStatus(animalForStatus, status);
                            System.out.println("Status zmieniony: " + animalForStatus);
                        }
                    } else {
                        System.out.println("Nie znaleziono zwierzaka o imieniu: " + nameForStatus);
                    }
                    break;

                case "5":
                    printHeader("NOWA WIZYTA");
                    System.out.print("Podaj imię zwierzaka do dodania wizyty: ");
                    String nameForVisit = scanner.nextLine();
                    Animal visitPatient = clinic.findByName(nameForVisit);
                    if (visitPatient != null) {
                        System.out.print("Podaj opis wizyty: ");
                        String description = scanner.nextLine();
                        System.out.print("Podaj cenę wizyty: ");
                        double price;
                        try {
                            price = Double.parseDouble(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Niepoprawna cena. Operacja przerwana.");
                            break;
                        }

                        Visit newVisit = new Visit(LocalDate.now(), description, visitPatient, price);
                        clinic.addVisit(newVisit);
                        System.out.println("Dodano wizytę: " + newVisit);
                    } else {
                        System.out.println("Nie znaleziono zwierzaka o imieniu: " + nameForVisit);
                    }
                    break;

                case "6":
                    printHeader("NOWA PŁATNOŚĆ");
                    System.out.print("Podaj imię zwierzaka do dodania płatności: ");
                    String nameForPayment = scanner.nextLine();
                    Animal paymentPatient = clinic.findByName(nameForPayment);
                    if (paymentPatient != null) {
                        System.out.print("Podaj kwotę płatności: ");
                        double amount;
                        try {
                            amount = Double.parseDouble(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Niepoprawna kwota. Operacja przerwana.");
                            break;
                        }
                        System.out.println("Wybierz rodzaj płatności:");
                        System.out.println("[1] Gotówka");
                        System.out.println("[2] BLIK");
                        System.out.println("[3] Karta");
                        System.out.print("Twój wybór: ");
                        String typeInput = scanner.nextLine();
                        PaymentType type = switch (typeInput) {
                            case "1" -> PaymentType.CASH;
                            case "2" -> PaymentType.BLIK;
                            case "3" -> PaymentType.CARD;
                            default -> {
                                System.out.println("Niepoprawna opcja. Płatność nie dodana.");
                                yield null;
                            }
                        };
                        if (type != null) {
                            Payment payment = new Payment(amount, type);
                            clinic.addPayment(paymentPatient, payment);
                            System.out.println("Dodano płatność: " + payment);
                        }
                    } else {
                        System.out.println("Nie znaleziono zwierzaka o imieniu: " + nameForPayment);
                    }
                    break;

                case "7":
                    printHeader("NOWY KLIENT");
                    System.out.print("Podaj imię klienta: ");
                    String clientFirstName = scanner.nextLine();
                    System.out.print("Podaj nazwisko klienta: ");
                    String clientLastName = scanner.nextLine();
                    System.out.print("Podaj numer telefonu: ");
                    String phoneNumber = scanner.nextLine();

                    Client newClient = new Client(clientFirstName, clientLastName, phoneNumber);
                    clinic.addClient(newClient);
                    System.out.println("Dodano klienta: " + newClient);
                    break;

                case "8":
                    printHeader("LISTA KLIENTÓW");
                    clinic.showClients();
                    break;

                case "9":
                    printHeader("LISTA WETERYNARZY");
                    clinic.showVets();
                    break;

                case "0":
                    running = false;
                    System.out.println("Koniec programu. Do widzenia!");
                    break;

                default:
                    System.out.println("Nieprawidłowa opcja, spróbuj ponownie.");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        printHeader("KLINIKA WETERYNARYJNA");
        System.out.println("Zwierzaki");
        System.out.println("  1. Dodaj nowego zwierzaka");
        System.out.println("  2. Pokaż wszystkich pacjentów");
        System.out.println("  3. Usuń zwierzaka");
        System.out.println("  4. Zmień status zwierzaka");
        System.out.println("Wizyty i płatności");
        System.out.println("  5. Dodaj wizytę");
        System.out.println("  6. Dodaj płatność dla zwierzaka");
        System.out.println("Klienci i weterynarze");
        System.out.println("  7. Dodaj klienta");
        System.out.println("  8. Pokaż klientów");
        System.out.println("  9. Pokaż weterynarzy");
        System.out.println();
        System.out.println("  0. Wyjście z programu");
        System.out.println(SEPARATOR);
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
    }

    private static Client chooseOwner(Scanner scanner, VetClinic clinic) {
        Client owner = null;
        while (owner == null) {
            System.out.println("Wybierz właściciela:");
            clinic.showClients();
            System.out.print("Podaj ID właściciela: ");
            try {
                owner = clinic.findClientById(Integer.parseInt(scanner.nextLine()));
                if (owner == null) {
                    System.out.println("Nie ma klienta o takim ID, spróbuj ponownie.");
                }
            } catch (NumberFormatException e) {
                System.out.println("ID musi być liczbą, spróbuj ponownie.");
            }
        }
        return owner;
    }

    private static void initializeData(VetClinic clinic) {
        clinic.addVet(new Vet("Jan", "Kowalski", "Chirurgia"));
        clinic.addVet(new Vet("Anna", "Nowak", "Szczepienia"));

        Client client1 = new Client("Piotr", "Zieliński", "501200300");
        Client client2 = new Client("Maria", "Wójcik", "602300400");
        Client client3 = new Client("Tomasz", "Lewandowski", "703400500");
        clinic.addClient(client1);
        clinic.addClient(client2);
        clinic.addClient(client3);

        clinic.addAnimal(new Animal("Fafik", AnimalSpecies.DOG, client1));
        clinic.addAnimal(new Animal("Puszek", AnimalSpecies.CAT, client1));
        clinic.addAnimal(new Animal("Artutek", AnimalSpecies.HAMSTER, client2));
        clinic.addAnimal(new Animal("Ćwik Maksiu", AnimalSpecies.PARROT, client3));
    }
}
