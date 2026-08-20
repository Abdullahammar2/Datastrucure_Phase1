/**
 * A list of passengers stored in a linked list.
 *
 * Every passenger is put inside a node, and every node knows the node
 * after it. We keep the first node (head) and the last node (tail) so
 * that adding at the end is fast.
 *
 * @author Group
 * @version Phase 1
 */
public class LinkedPassengerList {

    /**
     * One node of the linked list. It holds one passenger and a link
     * to the next node.
     */
    private class Node {

        /** The passenger inside this node. */
        private Passenger data;

        /** The next node, or null if this is the last one. */
        private Node next;

        /**
         * Makes a node that holds a passenger.
         *
         * @param data the passenger
         */
        private Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    /** The first node of the list. */
    private Node head;

    /** The last node of the list. */
    private Node tail;

    /** How many passengers are in the list. */
    private int count;

    /**
     * Makes an empty linked list.
     */
    public LinkedPassengerList() {
        head = null;
        tail = null;
        count = 0;
    }

    /**
     * Adds a passenger at the end of the list.
     *
     * @param p the passenger to add
     */
    public void add(Passenger p) {
        Node newNode = new Node(p);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        count++;
    }

    /**
     * Adds a passenger at the beginning of the list.
     * Nothing has to move, we only change the head.
     *
     * @param p the passenger to add
     */
    public void addAtFront(Passenger p) {
        Node newNode = new Node(p);
        newNode.next = head;
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
        count++;
    }

    /**
     * Deletes the passenger who has this passport number.
     *
     * @param passportNumber the passport number to delete
     * @return true if a passenger was deleted
     */
    public boolean remove(String passportNumber) {
        Node current = head;
        Node previous = null;
        while (current != null) {
            if (current.data.getPassportNumber().equalsIgnoreCase(passportNumber)) {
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
     * Deletes the first passenger in the list.
     */
    public void removeFirst() {
        if (head == null) {
            return;
        }
        head = head.next;
        if (head == null) {
            tail = null;
        }
        count--;
    }

    /**
     * Searches for a passenger by passport number.
     *
     * @param passportNumber the passport number to look for
     * @return the passenger, or null if there is no passenger with this passport
     */
    public Passenger searchByPassport(String passportNumber) {
        Node current = head;
        while (current != null) {
            if (current.data.getPassportNumber().equalsIgnoreCase(passportNumber)) {
                return current.data;
            }
            current = current.next;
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
        Node current = head;
        while (current != null) {
            if (current.data.getName().toLowerCase().contains(name.toLowerCase())) {
                if (found == 0) {
                    printHeader();
                }
                System.out.println(current.data);
                found++;
            }
            current = current.next;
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
        Node current = head;
        while (current != null) {
            if (current.data.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                if (found == 0) {
                    printHeader();
                }
                System.out.println(current.data);
                found++;
            }
            current = current.next;
        }
        return found;
    }

    /**
     * Prints all the passengers in the list.
     */
    public void display() {
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }
        printHeader();
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("Total: " + count + " passengers");
    }

    /**
     * Returns the passenger in position index.
     * We have to start from the head and walk to that position.
     *
     * @param index the position
     * @return the passenger, or null if the position is wrong
     */
    public Passenger get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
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
}
