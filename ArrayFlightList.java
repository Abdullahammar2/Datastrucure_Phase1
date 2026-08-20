/**
 * A list of flights stored inside an array.
 *
 * It works the same way as ArrayPassengerList but it holds flights.
 *
 * @author Group
 * @version Phase 1
 */
public class ArrayFlightList {

    /** The array that holds the flights. */
    private Flight[] list;

    /** How many flights are stored right now. */
    private int count;

    /**
     * Makes an empty list with space for 10 flights.
     */
    public ArrayFlightList() {
        list = new Flight[10];
        count = 0;
    }

    /**
     * Adds a flight at the end of the list.
     *
     * @param f the flight to add
     */
    public void add(Flight f) {
        if (count == list.length) {
            grow();
        }
        list[count] = f;
        count++;
    }

    /**
     * Deletes the flight that has this flight number.
     *
     * @param flightNumber the flight number to delete
     * @return true if a flight was deleted
     */
    public boolean remove(String flightNumber) {
        for (int i = 0; i < count; i++) {
            if (list[i].getFlightNumber().equalsIgnoreCase(flightNumber)) {
                for (int j = i; j < count - 1; j++) {
                    list[j] = list[j + 1];
                }
                list[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    /**
     * Searches for a flight by its number.
     *
     * @param flightNumber the flight number to look for
     * @return the flight, or null if it is not in the list
     */
    public Flight search(String flightNumber) {
        for (int i = 0; i < count; i++) {
            if (list[i].getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return list[i];
            }
        }
        return null;
    }

    /**
     * Prints all the flights in the list.
     */
    public void display() {
        if (count == 0) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.println("FLIGHT\tFROM\tTO\tTIME\tSTATUS");
        for (int i = 0; i < count; i++) {
            System.out.println(list[i]);
        }
        System.out.println("Total: " + count + " flights");
    }

    /**
     * Returns the flight in position index.
     *
     * @param index the position
     * @return the flight, or null if the position is wrong
     */
    public Flight get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return list[index];
    }

    /**
     * Returns how many flights are in the list.
     *
     * @return the number of flights
     */
    public int size() {
        return count;
    }

    /**
     * Makes a new array with double the size and copies the old one into it.
     */
    private void grow() {
        Flight[] bigger = new Flight[list.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = list[i];
        }
        list = bigger;
    }
}
