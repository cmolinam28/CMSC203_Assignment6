/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: Represents the Circus system, managing animals, persons, buildings,
 *              and tickets. Provides sorting, searching, and ticket generation.
 * Due Date: 12/08/2025
 * Platform/compiler: Java/Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Name: Corina Molina
 */

import java.util.ArrayList;

public class Circus {

    private ArrayList<Animal> animals;
    private ArrayList<Person> persons;
    private ArrayList<Building> buildings;
    private ArrayList<Ticket> tickets;

    // Constructor
    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
        tickets = new ArrayList<>();
    }

    // ============================
    // BUILDING METHODS
    // ============================

    public void addBuilding(Building b) {
        if (b != null)
            buildings.add(b);
    }

    public void displayBuildings() {
        if (buildings.isEmpty()) {
            System.out.println("No buildings added.");
            return;
        }
        for (Building b : buildings) {
            System.out.println(b.toString());
        }
    }

    // ============================
    // PERSON METHODS
    // ============================

    public void addPerson(Person p) {
        if (p != null)
            persons.add(p);
    }

    public void displayPersons() {
        if (persons.isEmpty()) {
            System.out.println("No persons added.");
            return;
        }
        for (Person p : persons) {
            System.out.println(p.toString());
        }
    }

    // ============================
    // ANIMAL METHODS
    // ============================

    public void addAnimal(Animal a) {
        if (a != null)
            animals.add(a);
    }

    public void displayAnimals() {
        if (animals.isEmpty()) {
            System.out.println("No animals added.");
            return;
        }
        for (Animal a : animals) {
            System.out.println(a.toString());
        }
    }

    // Selection sort by age
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }

            Animal temp = animals.get(i);
            animals.set(i, animals.get(minIndex));
            animals.set(minIndex, temp);
        }
    }

    // Selection sort by name
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName()
                        .compareToIgnoreCase(animals.get(minIndex).getName()) < 0) {
                    minIndex = j;
                }
            }

            Animal temp = animals.get(i);
            animals.set(i, animals.get(minIndex));
            animals.set(minIndex, temp);
        }
    }

    // Search for an animal by name
    public Animal searchAnimalByName(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name))
                return a;
        }
        return null;
    }

    // ============================
    // TICKET METHODS
    // ============================

    public void addTicket(Ticket t) {
        if (t != null)
            tickets.add(t);
    }

    public void displayTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No tickets generated.");
            return;
        }

        System.out.println("\n--- Ticket Summary ---");
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }

    // ========================================
    // BASIC TICKET METHOD (REQUIRED BY RUBRIC)
    // ========================================
    public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {

        try {
            DayOfWeek day = DayOfWeek.valueOf(dayOfWeek.toUpperCase());
            Ticket.CustomerType defaultCustomer = Ticket.CustomerType.ADULT;
            Ticket.SeatLocation defaultSeat = Ticket.SeatLocation.LOWER;

            Ticket ticket = new Ticket(basePrice, day, defaultCustomer, defaultSeat, 1);
            addTicket(ticket);
            return ticket;

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid day entered. Ticket NOT created.");
            return null;
        }
    }

    // ========================================
    // FULL TICKET METHOD USED BY DRIVER APP
    // ========================================
    public Ticket generateTicket(String dayOfWeek, double basePrice, int age,
                                 String customerType, String seatLocation, int quantity) {

        try {
            DayOfWeek day = DayOfWeek.valueOf(dayOfWeek.toUpperCase());
            Ticket.CustomerType cust = Ticket.CustomerType.valueOf(customerType.toUpperCase());
            Ticket.SeatLocation seat = Ticket.SeatLocation.valueOf(seatLocation.toUpperCase());

            Ticket ticket = new Ticket(basePrice, day, cust, seat, quantity);
            addTicket(ticket);
            return ticket;

        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid enum input. Ticket NOT created.");
            return null;
        }
    }

    // ============================
    // GETTERS FOR JUNIT TESTS
    // ============================

    public ArrayList<Animal> getAnimals() {
        return animals;
    }

    public ArrayList<Person> getPersons() {
        return persons;
    }

    public ArrayList<Building> getBuildings() {
        return buildings;
    }

    public ArrayList<Ticket> getTickets() {
        return tickets;
    }
}
