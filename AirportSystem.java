/**
 * Keeps all the passengers and flights of the airport.
 *
 * We save the same data two times, one time in the array lists and one
 * time in the linked lists. This is because the project asks us to build
 * the two structures and compare them, so both of them must contain the
 * same records.
 *
 * The boolean useLinked decides which structure we read from when we
 * search or display. Adding and deleting always happen in both.
 *
 * @author Group
 * @version Phase 1
 */
public class AirportSystem {

    /** Passengers saved in the array list. */
    private ArrayPassengerList arrayPassengers;

    /** Passengers saved in the linked list. */
    private LinkedPassengerList linkedPassengers;

    /** Flights saved in the array list. */
    private ArrayFlightList arrayFlights;

    /** Flights saved in the linked list. */
    private LinkedFlightList linkedFlights;

    /** If it is true we read from the linked lists, if false from the arrays. */
    private boolean useLinked;

    /**
     * Makes an empty airport system.
     */
    public AirportSystem() {
        arrayPassengers = new ArrayPassengerList();
        linkedPassengers = new LinkedPassengerList();
        arrayFlights = new ArrayFlightList();
        linkedFlights = new LinkedFlightList();
        useLinked = false;
    }

    /**
     * Adds a passenger to the array list and to the linked list.
     * It does not add the passenger if the passport number is already used.
     *
     * @param p the passenger to add
     * @return true if the passenger was added
     */
    public boolean addPassenger(Passenger p) {
        if (searchPassenger(p.getPassportNumber()) != null) {
            return false;
        }
        arrayPassengers.add(p);
        linkedPassengers.add(p);
        return true;
    }

    /**
     * Deletes a passenger from both lists.
     *
     * @param passportNumber the passport number of the passenger
     * @return true if the passenger was deleted
     */
    public boolean deletePassenger(String passportNumber) {
        boolean fromArray = arrayPassengers.remove(passportNumber);
        boolean fromLinked = linkedPassengers.remove(passportNumber);
        return fromArray && fromLinked;
    }

    /**
     * Searches for a passenger by passport number.
     *
     * @param passportNumber the passport number
     * @return the passenger, or null if he is not found
     */
    public Passenger searchPassenger(String passportNumber) {
        if (useLinked) {
            return linkedPassengers.searchByPassport(passportNumber);
        } else {
            return arrayPassengers.searchByPassport(passportNumber);
        }
    }

    /**
     * Prints the passengers that have this name or part of it.
     *
     * @param name the name to look for
     * @return how many passengers were found
     */
    public int searchPassengerByName(String name) {
        if (useLinked) {
            return linkedPassengers.searchByName(name);
        } else {
            return arrayPassengers.searchByName(name);
        }
    }

    /**
     * Prints all the passengers of one flight.
     *
     * @param flightNumber the flight number
     * @return how many passengers were found
     */
    public int searchPassengerByFlight(String flightNumber) {
        if (useLinked) {
            return linkedPassengers.searchByFlight(flightNumber);
        } else {
            return arrayPassengers.searchByFlight(flightNumber);
        }
    }

    /**
     * Prints all the passengers.
     */
    public void displayPassengers() {
        if (useLinked) {
            linkedPassengers.display();
        } else {
            arrayPassengers.display();
        }
    }

    /**
     * Adds a flight to the array list and to the linked list.
     * It does not add the flight if the flight number is already used.
     *
     * @param f the flight to add
     * @return true if the flight was added
     */
    public boolean addFlight(Flight f) {
        if (searchFlight(f.getFlightNumber()) != null) {
            return false;
        }
        arrayFlights.add(f);
        linkedFlights.add(f);
        return true;
    }

    /**
     * Deletes a flight from both lists.
     *
     * @param flightNumber the flight number
     * @return true if the flight was deleted
     */
    public boolean deleteFlight(String flightNumber) {
        boolean fromArray = arrayFlights.remove(flightNumber);
        boolean fromLinked = linkedFlights.remove(flightNumber);
        return fromArray && fromLinked;
    }

    /**
     * Searches for a flight by its number.
     *
     * @param flightNumber the flight number
     * @return the flight, or null if it is not found
     */
    public Flight searchFlight(String flightNumber) {
        if (useLinked) {
            return linkedFlights.search(flightNumber);
        } else {
            return arrayFlights.search(flightNumber);
        }
    }

    /**
     * Prints all the flights.
     */
    public void displayFlights() {
        if (useLinked) {
            linkedFlights.display();
        } else {
            arrayFlights.display();
        }
    }

    /**
     * Changes the structure that we read from.
     */
    public void switchStructure() {
        useLinked = !useLinked;
    }

    /**
     * Returns the name of the structure we are reading from now.
     *
     * @return the name of the structure
     */
    public String getStructureName() {
        if (useLinked) {
            return "Linked List";
        } else {
            return "Array List";
        }
    }

    /**
     * Checks that the array lists and the linked lists still have the
     * same records in the same order.
     *
     * @return true if they are the same
     */
    public boolean checkBothLists() {
        if (arrayPassengers.size() != linkedPassengers.size()) {
            return false;
        }
        for (int i = 0; i < arrayPassengers.size(); i++) {
            String fromArray = arrayPassengers.get(i).getPassportNumber();
            String fromLinked = linkedPassengers.get(i).getPassportNumber();
            if (!fromArray.equals(fromLinked)) {
                return false;
            }
        }
        return arrayFlights.size() == linkedFlights.size();
    }

    /**
     * Returns how many passengers we have.
     *
     * @return the number of passengers
     */
    public int passengerCount() {
        return arrayPassengers.size();
    }

    /**
     * Returns how many flights we have.
     *
     * @return the number of flights
     */
    public int flightCount() {
        return arrayFlights.size();
    }

    /**
     * Puts some flights and passengers in the system so we can test it.
     */
    public void loadSampleData() {
        addFlight(new Flight("RJ501", "Amman", "Dubai", "08:15", "Scheduled"));
        addFlight(new Flight("RJ118", "Amman", "London", "10:40", "Boarding"));
        addFlight(new Flight("EK902", "Dubai", "Amman", "13:05", "Delayed"));
        addFlight(new Flight("TK814", "Istanbul", "Amman", "15:30", "Scheduled"));
        addFlight(new Flight("MS706", "Cairo", "Amman", "17:45", "Departed"));
        addFlight(new Flight("QR402", "Doha", "Amman", "19:20", "Scheduled"));
        addFlight(new Flight("SV553", "Jeddah", "Amman", "21:00", "Cancelled"));
        addFlight(new Flight("LH690", "Frankfurt", "Amman", "23:35", "Scheduled"));

        addPassenger(new Passenger("A1234567", "Ahmad Nasser", 34, "Jordan", "RJ501", "Business"));
        addPassenger(new Passenger("B2345678", "Layla Haddad", 27, "Jordan", "RJ501", "Economy"));
        addPassenger(new Passenger("C3456789", "Omar Khalil", 41, "Palestine", "RJ501", "First"));
        addPassenger(new Passenger("D4567890", "Sara Mansour", 19, "Lebanon", "RJ118", "Economy"));
        addPassenger(new Passenger("E5678901", "Ahmad Zaid", 52, "Jordan", "RJ118", "Business"));
        addPassenger(new Passenger("F6789012", "Nour Saleh", 30, "Syria", "EK902", "Economy"));
        addPassenger(new Passenger("G7890123", "Yousef Barakat", 45, "Jordan", "EK902", "First"));
        addPassenger(new Passenger("H8901234", "Rana Odeh", 23, "Jordan", "TK814", "Economy"));
        addPassenger(new Passenger("I9012345", "Khalid Amin", 38, "Egypt", "MS706", "Business"));
        addPassenger(new Passenger("J0123456", "Huda Faris", 29, "Jordan", "QR402", "Economy"));
        addPassenger(new Passenger("K1234509", "Tariq Sabbagh", 61, "Jordan", "QR402", "First"));
        addPassenger(new Passenger("L2345609", "Maha Darwish", 26, "Iraq", "LH690", "Economy"));
    }
}
