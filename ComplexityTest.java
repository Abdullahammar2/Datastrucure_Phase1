/**
 * Measures how much time the operations really take in the two structures,
 * and prints a table so we can compare them.
 *
 * We test with 4 different sizes, and every size is the double of the one
 * before it. So if an operation is O(n) the time should become about 2
 * times bigger every row, and if it is O(n^2) it should become about 4
 * times bigger.
 *
 * Every measurement is done 3 times and we keep the smallest time,
 * because the computer can be busy with other programs and this makes
 * the time bigger, never smaller.
 *
 * @author Group
 * @version Phase 1
 */
public class ComplexityTest {

    /** The sizes we test with. Every one is the double of the one before. */
    private static int[] sizes = {5000, 10000, 20000, 40000};

    /** How many times we search in the search test. */
    private static int SEARCH_TIMES = 50;

    /** How many positions we read in the get test. */
    private static int GET_TIMES = 500;

    /**
     * Empty constructor.
     */
    public ComplexityTest() {
    }

    /**
     * Starts the test.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        run();
    }

    /**
     * Runs all the tests and prints the tables.
     */
    public static void run() {
        System.out.println();
        System.out.println("Time complexity test, all the times are in milliseconds.");
        System.out.println("Wait a few seconds please...");

        testAddAtEnd();
        testAddAtFront();
        testSearch();
        testDeleteFromFront();
        testGetByIndex();
        printBigOTable();
    }

    /**
     * Tests adding n passengers at the end of the two lists.
     */
    private static void testAddAtEnd() {
        System.out.println();
        System.out.println("1) ADD AT THE END");
        printHeader();

        for (int s = 0; s < sizes.length; s++) {
            int n = sizes[s];
            Passenger[] data = makeData(n);

            long arrayTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                ArrayPassengerList list = new ArrayPassengerList();
                for (int i = 0; i < n; i++) {
                    list.add(data[i]);
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < arrayTime) {
                    arrayTime = time;
                }
            }

            long linkedTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                LinkedPassengerList list = new LinkedPassengerList();
                for (int i = 0; i < n; i++) {
                    list.add(data[i]);
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < linkedTime) {
                    linkedTime = time;
                }
            }

            printRow(n, arrayTime, linkedTime);
        }
        System.out.println("Both are fast here, the times are too small to be exact.");
    }

    /**
     * Tests adding n passengers at the beginning of the two lists.
     */
    private static void testAddAtFront() {
        System.out.println();
        System.out.println("2) ADD AT THE FRONT");
        printHeader();

        for (int s = 0; s < sizes.length; s++) {
            int n = sizes[s];
            Passenger[] data = makeData(n);

            long arrayTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                ArrayPassengerList list = new ArrayPassengerList();
                for (int i = 0; i < n; i++) {
                    list.addAtFront(data[i]);
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < arrayTime) {
                    arrayTime = time;
                }
            }

            long linkedTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                LinkedPassengerList list = new LinkedPassengerList();
                for (int i = 0; i < n; i++) {
                    list.addAtFront(data[i]);
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < linkedTime) {
                    linkedTime = time;
                }
            }

            printRow(n, arrayTime, linkedTime);
        }
        System.out.println("The array must move all the elements, so it gets about 4 times");
        System.out.println("slower every row. The linked list only changes the head.");
    }

    /**
     * Tests searching for a passport number that does not exist, which is
     * the worst case because we must look at every element.
     */
    private static void testSearch() {
        System.out.println();
        System.out.println("3) SEARCH (worst case, the passport is not in the list)");
        printHeader();

        for (int s = 0; s < sizes.length; s++) {
            int n = sizes[s];
            Passenger[] data = makeData(n);

            ArrayPassengerList arrayList = new ArrayPassengerList();
            LinkedPassengerList linkedList = new LinkedPassengerList();
            for (int i = 0; i < n; i++) {
                arrayList.add(data[i]);
                linkedList.add(data[i]);
            }

            long arrayTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                for (int i = 0; i < SEARCH_TIMES; i++) {
                    arrayList.searchByPassport("XXXXXXX");
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < arrayTime) {
                    arrayTime = time;
                }
            }

            long linkedTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                for (int i = 0; i < SEARCH_TIMES; i++) {
                    linkedList.searchByPassport("XXXXXXX");
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < linkedTime) {
                    linkedTime = time;
                }
            }

            printRow(n, arrayTime, linkedTime);
        }
        System.out.println("Both are O(n) because both must look at every element.");
    }

    /**
     * Tests deleting all the passengers from the beginning of the lists.
     */
    private static void testDeleteFromFront() {
        System.out.println();
        System.out.println("4) DELETE FROM THE FRONT");
        printHeader();

        for (int s = 0; s < sizes.length; s++) {
            int n = sizes[s];
            Passenger[] data = makeData(n);

            long arrayTime = 0;
            for (int r = 0; r < 3; r++) {
                ArrayPassengerList list = new ArrayPassengerList();
                for (int i = 0; i < n; i++) {
                    list.add(data[i]);
                }
                // we start counting the time only now, because filling the
                // list is not the thing we want to measure
                long start = System.nanoTime();
                while (!list.isEmpty()) {
                    list.removeFirst();
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < arrayTime) {
                    arrayTime = time;
                }
            }

            long linkedTime = 0;
            for (int r = 0; r < 3; r++) {
                LinkedPassengerList list = new LinkedPassengerList();
                for (int i = 0; i < n; i++) {
                    list.add(data[i]);
                }
                long start = System.nanoTime();
                while (!list.isEmpty()) {
                    list.removeFirst();
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < linkedTime) {
                    linkedTime = time;
                }
            }

            printRow(n, arrayTime, linkedTime);
        }
        System.out.println("Same as adding at the front, the array must move everything again.");
    }

    /**
     * Tests reading elements by their position. Here the array is much
     * better because it can go directly to any position.
     */
    private static void testGetByIndex() {
        System.out.println();
        System.out.println("5) GET BY POSITION (" + GET_TIMES + " times)");
        printHeader();

        for (int s = 0; s < sizes.length; s++) {
            int n = sizes[s];
            Passenger[] data = makeData(n);

            ArrayPassengerList arrayList = new ArrayPassengerList();
            LinkedPassengerList linkedList = new LinkedPassengerList();
            for (int i = 0; i < n; i++) {
                arrayList.add(data[i]);
                linkedList.add(data[i]);
            }

            long arrayTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                for (int i = 0; i < GET_TIMES; i++) {
                    arrayList.get(i * (n / GET_TIMES));
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < arrayTime) {
                    arrayTime = time;
                }
            }

            long linkedTime = 0;
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                for (int i = 0; i < GET_TIMES; i++) {
                    linkedList.get(i * (n / GET_TIMES));
                }
                long time = System.nanoTime() - start;
                if (r == 0 || time < linkedTime) {
                    linkedTime = time;
                }
            }

            printRow(n, arrayTime, linkedTime);
        }
        System.out.println("We read the same number of positions every row, but the linked list");
        System.out.println("gets slower because it walks from the head. The array does not change.");
    }

    /**
     * Prints the table of the theoretical complexity.
     */
    private static void printBigOTable() {
        System.out.println();
        System.out.println("Big-O of the two structures:");
        System.out.println();
        System.out.println("Operation\t\tArray\tLinked");
        System.out.println("add at the end\t\tO(1)\tO(1)");
        System.out.println("add at the front\tO(n)\tO(1)");
        System.out.println("get by position\t\tO(1)\tO(n)");
        System.out.println("search\t\t\tO(n)\tO(n)");
        System.out.println("delete from front\tO(n)\tO(1)");
        System.out.println("delete from end\t\tO(1)\tO(n)");
        System.out.println("delete by passport\tO(n)\tO(n)");
        System.out.println();
        System.out.println("Best case of the search is O(1) if the passenger we want is the first");
        System.out.println("one. Average case and worst case are both O(n) because the list is");
        System.out.println("not sorted.");
        System.out.println();
        System.out.println("For the memory, the array can have empty places we are not using, and");
        System.out.println("the linked list needs one extra link in every node.");
    }

    /**
     * Makes n passengers so we can fill the lists with them.
     *
     * @param n how many passengers we want
     * @return an array of n passengers
     */
    private static Passenger[] makeData(int n) {
        Passenger[] data = new Passenger[n];
        for (int i = 0; i < n; i++) {
            data[i] = new Passenger("P" + i, "Passenger " + i, 20 + (i % 50),
                    "Jordan", "RJ" + (i % 8), "Economy");
        }
        return data;
    }

    /**
     * Prints the titles of the columns.
     */
    private static void printHeader() {
        System.out.println("n\tArray\tLinked");
    }

    /**
     * Prints one line of the table.
     *
     * @param n the size we tested
     * @param arrayTime the time of the array list in nanoseconds
     * @param linkedTime the time of the linked list in nanoseconds
     */
    private static void printRow(int n, long arrayTime, long linkedTime) {
        System.out.printf("%d\t%.2f\t%.2f%n", n,
                arrayTime / 1000000.0, linkedTime / 1000000.0);
    }
}
