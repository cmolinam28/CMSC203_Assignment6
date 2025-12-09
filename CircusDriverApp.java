/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: Driver application for Bob's Circus Management System.
 *              Provides a menu for adding animals, persons, buildings,
 *              generating ticket purchase summaries, sorting, and searching.
 * Due Date: 12/08/2025
 * Platform/compiler: Java/Eclipse
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from any student or source.
 * I have not given my code to any student.
 *
 * Name: Corina Molina
 */


import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {

    public static void main(String[] args) {

        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");

                // VALIDATE INTEGER INPUT
                int choice = 0;
                boolean validInput = false;

                while (!validInput) {
                    try {
                        choice = validateInput(scanner);
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage());
                        System.out.print("Please enter a valid number: ");
                    }
                }

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;

                    case 2:
                        handleAddPerson(circus, scanner);
                        break;

                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;

                    case 4:
                        handleGenerateTicket(scanner);
                        break;

                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("----------------------");
                        circus.displayAnimals();
                        break;

                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("----------------------");
                        circus.displayPersons();
                        break;

                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("------------------------");
                        circus.displayBuildings();
                        break;

                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;

                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;

                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine();
                        String searchName = scanner.nextLine();
                        Animal found = circus.searchAnimalByName(searchName);
                        if (found != null) {
                            System.out.println("Animal found: " + found);
                        } else {
                            System.out.println("Animal not found.");
                        }
                        break;

                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose again.");
                }

            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }

        scanner.close();
    }

    // VALIDATE INPUT METHOD
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear bad input
            throw new CustomInputMismatchException("Invalid input! Please enter a number.");
        }
    }

    // ======================================
    // ADD ANIMAL
    // ======================================
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        scanner.nextLine();

        System.out.print("Enter animal name: ");
        String name = scanner.nextLine();

        System.out.print("Enter species: ");
        String species = scanner.nextLine();

        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter animal type (dog, lion, horse, bird): ");
        String type = scanner.nextLine().trim().toLowerCase();

        Animal a = null;

        switch (type) {
            case "dog":
                a = new Dog(name, age, species, color);
                break;
            case "lion":
                a = new Lion(name, age, species, color);
                break;
            case "horse":
                a = new Horse(name, age, species, color);
                break;
            case "bird":
                a = new Bird(name, age, species, color);
                break;
            default:
                System.out.println("Invalid type. Animal not added.");
                return;
        }

        circus.addAnimal(a);
        System.out.println("Animal added successfully!");
    }

    // ======================================
    // ADD PERSON
    // ======================================
    private static void handleAddPerson(Circus circus, Scanner scanner) {
        scanner.nextLine(); 

        System.out.print("Enter person name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        System.out.print("Enter years worked: ");
        int years = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter role (clerk, acrobatic): ");
        String role = scanner.nextLine().trim().toLowerCase();

        Person p = null;

        switch (role) {
            case "clerk":
                p = new Clerk(name, age, years, role);
                break;

            case "acrobatic":
                p = new Acrobatic(name, age, years, role);
                break;

            default:
                System.out.println("Invalid role. Person NOT added.");
                return;
        }

        circus.addPerson(p);
        System.out.println("Person added successfully!");
    }

    // ======================================
    // ADD BUILDING
    // ======================================
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        scanner.nextLine();

        System.out.println("Building Types: Arena, TicketingOffice");
        System.out.print("Enter building type: ");
        String type = scanner.nextLine().trim().toLowerCase();

        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        System.out.print("Enter length: ");
        double length = scanner.nextDouble();

        System.out.print("Enter width: ");
        double width = scanner.nextDouble();
        scanner.nextLine();

        Building b = null;

        if (type.equals("arena")) {
            b = new Arena(color, length, width);
        } else if (type.equals("ticketingoffice")) {
            b = new TicketingOffice(color, length, width);
        } else {
            System.out.println("Invalid building type.");
            return;
        }

        circus.addBuilding(b);
        System.out.println("Building added successfully!");
    }

    // ======================================
    // GENERATE TICKET (CALCULATION METHOD)
    // ======================================
    private static void handleGenerateTicket(Scanner scanner) {

        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {

            // Select day
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }

            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Customer type
            System.out.println("\nCustomer Type:");
            System.out.println("1. Child (10%)");
            System.out.println("2. Student (10%)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5%)");

            System.out.print("\nEnter your choice: ");
            int cChoice = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerName = "";

            switch (cChoice) {
                case 1: customerDiscount = 0.10; customerName = "child"; break;
                case 2: customerDiscount = 0.10; customerName = "student"; break;
                case 3: customerDiscount = 0.0;  customerName = "adult"; break;
                case 4: customerDiscount = 0.05; customerName = "senior"; break;
                default:
                    System.out.println("Invalid choice.");
                    continue;
            }

            // Seat selection
            System.out.println("\nSeat Location:");
            System.out.println("1. Lower");
            System.out.println("2. T-Level (double price)");
            System.out.println("3. Upper (5%)");

            System.out.print("\nEnter your choice: ");
            int seatChoice = scanner.nextInt();
            scanner.nextLine();

            double seatMultiplier = 1.0;
            double seatDiscount = 0.0;

            switch (seatChoice) {
                case 1: break; // Lower → normal
                case 2: seatMultiplier = 2.0; break; // T-level
                case 3: seatDiscount = 0.05; break; // Upper
                default:
                    System.out.println("Invalid seat option.");
                    continue;
            }

            System.out.print("\nEnter number of tickets: ");
            int qty = scanner.nextInt();
            scanner.nextLine();

            // PRICE CALCULATION
            double ticketPrice = basePrice;

            ticketPrice = ticketPrice * (1 - dayDiscount);
            ticketPrice = ticketPrice * (1 - customerDiscount);
            ticketPrice = ticketPrice * seatMultiplier;
            ticketPrice = ticketPrice * (1 - seatDiscount);

            double batchTotal = ticketPrice * qty;
            totalAmount += batchTotal;

            // CORRECTED OUTPUT FORMAT ⬇⬇⬇
            ticketDetails.append(
                qty + " " + customerName.toLowerCase() +
                String.format(" $%.2f (Day: %s, Day Discount: %.0f%%, Customer Type Discount: %.0f%%)%n",
                        batchTotal,
                        selectedDay.name(),
                        dayDiscount * 100,
                        customerDiscount * 100)
            );

            // Add more?
            System.out.print("\nAdd more tickets? (y/n): ");
            String again = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = again.equals("y");
        }

        System.out.println("\n--- Ticket Summary ---");
        System.out.println(ticketDetails);

        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!\n");
        
        System.exit(0);
    }

}
