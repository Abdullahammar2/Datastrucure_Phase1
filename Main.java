import java.util.Scanner;

/**
 * The main class. It shows the menu and reads what the user wants to do.
 *
 * @author Group
 * @version Phase 1
 */
public class Main {
    /** Used to read what the user types. */
    private static Scanner input = new Scanner(System.in);
    /** The airport system that holds all the data. */
    private static AirportSystem system = new AirportSystem();

    /**
     * Empty constructor.
     */
    public Main() {
    }

    /**
     * Starts the program.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        system.loadSampleData();

        System.out.println("Smart Airport Management System");
        System.out.println("Phase 1 - Array List and Linked List");

        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = readInt("Enter your choice");

            if (choice == 1) {
                addPassenger();
            } else if (choice == 2) {
                deletePassenger();
            } else if (choice == 3) {
                searchByPassport();
            } else if (choice == 4) {
                searchByName();
            } else if (choice == 5) {
                passengersOfFlight();
            } else if (choice == 6) {
                system.displayPassengers();
            } else if (choice == 7) {
                addFlight();
            } else if (choice == 8) {
                deleteFlight();
            } else if (choice == 9) {
                searchFlight();
            } else if (choice == 10) {
                system.displayFlights();
            } else if (choice == 11) {
                system.switchStructure();
                System.out.println("Now reading from the " + system.getStructureName() + ".");
            } else if (choice == 12) {
                checkLists();
            } else if (choice == 13) {
                ComplexityTest.run();
            } else if (choice == 0) {
                System.out.println("Goodbye.");
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }
    }

    /**
     * Prints the menu on the screen.
     */
    private static void printMenu() {
        System.out.println();
        System.out.println("--- MENU --- (reading from the " + system.getStructureName() + ")");
        System.out.println("1.  Add passenger");
        System.out.println("2.  Delete passenger");
        System.out.println("3.  Search passenger by passport number");
        System.out.println("4.  Search passenger by name");
        System.out.println("5.  Show passengers of a flight");
        System.out.println("6.  Display all passengers");
        System.out.println("7.  Add flight");
        System.out.println("8.  Delete flight");
        System.out.println("9.  Search flight");
        System.out.println("10. Display all flights");
        System.out.println("11. Change structure (array / linked)");
        System.out.println("12. Check that both structures are the same");
        System.out.println("13. Run the time complexity test");
        System.out.println("0.  Exit");
    }

    /**
     * Reads a new passenger from the user and adds him.
     */
    private static void addPassenger() {
        System.out.print("Passport number: ");
        String passport = input.nextLine();
        System.out.print("Name: ");
        String name = input.nextLine();
        int age = readInt("Age");
        System.out.print("Nationality: ");
        String nationality = input.nextLine();
        System.out.print("Flight number: ");
        String flight = input.nextLine();
        System.out.print("Class (First / Business / Economy): ");
        String travelClass = input.nextLine();

        Passenger p = new Passenger(passport, name, age, nationality, flight, travelClass);
        if (system.addPassenger(p)) {
            System.out.println("The passenger was added.");
        } else {
            System.out.println("This passport number is already used.");
        }
    }

    /**
     * Deletes a passenger.
     */
    private static void deletePassenger() {
        System.out.print("Passport number to delete: ");
        String passport = input.nextLine();
        if (system.deletePassenger(passport)) {
            System.out.println("The passenger was deleted from both structures.");
        } else {
            System.out.println("There is no passenger with this passport number.");
        }
    }

    /**
     * Searches for a passenger by passport number.
     */
    private static void searchByPassport() {
        System.out.print("Passport number: ");
        String passport = input.nextLine();
        Passenger p = system.searchPassenger(passport);
        if (p == null) {
            System.out.println("There is no passenger with this passport number.");
        } else {
            System.out.println("PASSPORT\tNAME\tAGE\tNATIONALITY\tFLIGHT\tCLASS");
            System.out.println(p);
        }
    }

    /**
     * Searches for passengers by name.
     */
    private static void searchByName() {
        System.out.print("Name: ");
        String name = input.nextLine();
        int found = system.searchPassengerByName(name);
        if (found == 0) {
            System.out.println("No passenger has this name.");
        } else {
            System.out.println("Found " + found + " passengers.");
        }
    }

    /**
     * Shows the passengers of one flight.
     */
    private static void passengersOfFlight() {
        System.out.print("Flight number: ");
        String flight = input.nextLine();
        int found = system.searchPassengerByFlight(flight);
        if (found == 0) {
            System.out.println("There are no passengers on this flight.");
        } else {
            System.out.println("Found " + found + " passengers on flight " + flight + ".");
        }
    }

    /**
     * Reads a new flight from the user and adds it.
     */
    private static void addFlight() {
        System.out.print("Flight number: ");
        String number = input.nextLine();
        System.out.print("Departure city: ");
        String from = input.nextLine();
        System.out.print("Arrival city: ");
        String to = input.nextLine();
        System.out.print("Departure time (HH:MM): ");
        String time = input.nextLine();
        System.out.print("Status: ");
        String status = input.nextLine();

        Flight f = new Flight(number, from, to, time, status);
        if (system.addFlight(f)) {
            System.out.println("The flight was added.");
        } else {
            System.out.println("This flight number is already used.");
        }
    }

    /**
     * Deletes a flight.
     */
    private static void deleteFlight() {
        System.out.print("Flight number to delete: ");
        String number = input.nextLine();
        if (system.deleteFlight(number)) {
            System.out.println("The flight was deleted from both structures.");
        } else {
            System.out.println("There is no flight with this number.");
        }
    }

    /**
     * Searches for a flight.
     */
    private static void searchFlight() {
        System.out.print("Flight number: ");
        String number = input.nextLine();
        Flight f = system.searchFlight(number);
        if (f == null) {
            System.out.println("There is no flight with this number.");
        } else {
            System.out.println("FLIGHT\tFROM\tTO\tTIME\tSTATUS");
            System.out.println(f);
        }
    }

    /**
     * Checks that the two structures still hold the same data.
     */
    private static void checkLists() {
        System.out.println("Passengers in the array list : " + system.passengerCount());
        System.out.println("Flights in the array list    : " + system.flightCount());
        if (system.checkBothLists()) {
            System.out.println("OK, the two structures have the same records.");
        } else {
            System.out.println("ERROR, the two structures are different.");
        }
    }

    /**
     * Asks the user for a number and repeats the question if he does not
     * type a number.
     *
     * @param message the message to show
     * @return the number the user typed
     */
    private static int readInt(String message) {
        while (true) {
            System.out.print(message + ": ");
            String line = input.nextLine();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
        }
    }
}
