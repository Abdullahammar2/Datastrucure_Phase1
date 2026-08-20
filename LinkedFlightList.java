/**
 * A list of flights stored in a linked list.
 *
 * It works the same way as LinkedPassengerList but it holds flights.
 *
 * @author Group
 * @version Phase 1
 */
public class LinkedFlightList {

    /**
     * One node of the linked list. It holds one flight and a link to
     * the next node.
     */
    private class Node {

        /** The flight inside this node. */
        private Flight data;

        /** The next node, or null if this is the last one. */
        private Node next;

        /**
         * Makes a node that holds a flight.
         *
         * @param data the flight
         */
        private Node(Flight data) {
            this.data = data;
            this.next = null;
        }
    }

    /** The first node of the list. */
    private Node head;

    /** The last node of the list. */
    private Node tail;

    /** How many flights are in the list. */
    private int count;

    /**
     * Makes an empty linked list.
     */
    public LinkedFlightList() {
        head = null;
        tail = null;
        count = 0;
    }

    /**
     * Adds a flight at the end of the list.
     *
     * @param f the flight to add
     */
    public void add(Flight f) {
        Node newNode = new Node(f);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        count++;
    }

    /**
     * Deletes the flight that has this flight number.
     *
     * @param flightNumber the flight number to delete
     * @return true if a flight was deleted
     */
    public boolean remove(String flightNumber) {
        Node current = head;
        Node previous = null;
        while (current != null) {
            if (current.data.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                if (current == tail) {
                    tail = previous;
                }
                count--;
                return true;
            }
            previous = current;
            current = current.next;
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
        Node current = head;
        while (current != null) {
            if (current.data.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    /**
     * Prints all the flights in the list.
     */
    public void display() {
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.println("FLIGHT\tFROM\tTO\tTIME\tSTATUS");
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("Total: " + count + " flights");
    }

    /**
     * Returns how many flights are in the list.
     *
     * @return the number of flights
     */
    public int size() {
        return count;
    }
}
