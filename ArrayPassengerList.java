/**
 * A list of passengers stored inside an array.
 *
 * The array has a fixed length, so when it becomes full we make a bigger
 * array and copy everything into it.
 *
 * @author Group
 * @version Phase 1
 */
public class ArrayPassengerList {

    /** The array that holds the passengers. */
    private Passenger[] list;

    /** How many passengers are stored right now. */
    private int count;

    /**
     * Makes an empty list with space for 10 passengers.
     */
    public ArrayPassengerList() {
        list = new Passenger[10];
        count = 0;
    }

    /**
     * Adds a passenger at the end of the list.
     *
     * @param p the passenger to add
     */
    public void add(Passenger p) {
        if (count == list.length) {
            grow();
        }
        list[count] = p;
        count++;
    }

    /**
     * Adds a passenger at the beginning of the list.
     * All the other passengers must move one place to the right.
     *
     * @param p the passenger to add
     */
    public void addAtFront(Passenger p) {
        if (count == list.length) {
            grow();
        }
        // move everything to the right, starting from the end
        for (int i = count; i > 0; i--) {
            list[i] = list[i - 1];
        }
        list[0] = p;
        count++;
    }

    /**
     * Deletes the passenger who has this passport number.
     *
     * @param passportNumber the passport number to delete
     * @return true if a passenger was deleted
     */
    public boolean remove(String passportNumber) {
        for (int i = 0; i < count; i++) {
            if (list[i].getPassportNumber().equalsIgnoreCase(passportNumber)) {
                removeAt(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Deletes the passenger in position index.
     *
     * @param index the position to delete
     */
    public void removeAt(int index) {
        if (index < 0 || index >= count) {
            return;
        }
        // move everything after it one place to the left
        for (int i = index; i < count - 1; i++) {
            list[i] = list[i + 1];
        }
        list[count - 1] = null;
        count--;
    }

    /**
     * Deletes the first passenger in the list.
     */
    public void removeFirst() {
        removeAt(0);
    }

    /**
     * Searches for a passenger by passport number.
     *
     * @param passportNumber the passport number to look for
     * @return the passenger, or null if there is no passenger with this passport
     */
    public Passenger searchByPassport(String passportNumber) {
        for (int i = 0; i < count; i++) {
            if (list[i].getPassportNumber().equalsIgnoreCase(passportNumber)) {
                return list[i];
            }
        }
        return null;
    }

    /**
     * Prints every passenger whose name contains the text we are looking for.
     *
     * @param name the name or part of the name
     * @return how many passengers were found
     */
    public int searchByName(String name) {
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (list[i].getName().toLowerCase().contains(name.toLowerCase())) {
                if (found == 0) {
                    printHeader();
                }
                System.out.println(list[i]);
                found++;
            }
        }
        return found;
    }

    /**
     * Prints every passenger who is travelling on this flight.
     *
     * @param flightNumber the flight number
     * @return how many passengers were found
     */
    public int searchByFlight(String flightNumber) {
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (list[i].getFlightNumber().equalsIgnoreCase(flightNumber)) {
                if (found == 0) {
                    printHeader();
                }
                System.out.println(list[i]);
                found++;
            }
        }
        return found;
    }

    /**
     * Prints all the passengers in the list.
     */
    public void display() {
        if (count == 0) {
            System.out.println("The list is empty.");
            return;
        }
        printHeader();
        for (int i = 0; i < count; i++) {
            System.out.println(list[i]);
        }
        System.out.println("Total: " + count + " passengers");
    }

    /**
     * Returns the passenger in position index.
     *
     * @param index the position
     * @return the passenger, or null if the position is wrong
     */
    public Passenger get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return list[index];
    }

    /**
     * Returns how many passengers are in the list.
     *
     * @return the number of passengers
     */
    public int size() {
        return count;
    }

    /**
     * Checks if the list is empty.
     *
     * @return true if there are no passengers
     */
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Prints the titles of the columns.
     */
    private void printHeader() {
        System.out.println("PASSPORT\tNAME\tAGE\tNATIONALITY\tFLIGHT\tCLASS");
    }

    /**
     * Makes a new array with double the size and copies the old one into it.
     */
    private void grow() {
        Passenger[] bigger = new Passenger[list.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = list[i];
        }
        list = bigger;
    }
}
