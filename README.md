# Smart Airport Management System - Phase 1

Data Structures and Algorithms (602221) - University of Petra
Phase 1: passenger and flight records using an Array-Based List and a
Linked-Based List, with the time complexity analysis.

## How to run it

```
javac -d out *.java
java -cp out Main
```

To run only the time complexity test:

```
java -cp out ComplexityTest
```

The program already has 12 passengers and 8 flights inside it, so we can
try all the options directly.

## The classes

| Class | What it does |
|---|---|
| `Passenger` | passport number, name, age, nationality, flight number, class |
| `Flight` | flight number, from, to, departure time, status |
| `ArrayPassengerList` | passengers saved in an array |
| `LinkedPassengerList` | passengers saved in a linked list |
| `ArrayFlightList` | flights saved in an array |
| `LinkedFlightList` | flights saved in a linked list |
| `AirportSystem` | keeps all the lists and does the operations |
| `Main` | the menu |
| `ComplexityTest` | measures the time and prints the comparison table |

## The operations

Passengers: add, delete, search by passport number, search by name, show
all the passengers of one flight, display all.

Flights: add, delete, search by flight number, display all.

We save the same records two times, one time in the array lists and one
time in the linked lists, because we need to compare the two structures.
Option 11 changes the structure that we read from, and option 12 checks
that the two of them still have the same records.

## Time complexity

n is the number of records.

| Operation | Array List | Linked List |
|---|---|---|
| add at the end | O(1) | O(1) |
| add at the front | O(n) | O(1) |
| get by position | O(1) | O(n) |
| search | O(n) | O(n) |
| delete from the front | O(n) | O(1) |
| delete from the end | O(1) | O(n) |
| delete by passport | O(n) | O(n) |

Best case of the search is O(1) if the passenger we want is the first one.
Average case and worst case are both O(n) because the list is not sorted.

## The results of the test

`ComplexityTest` measures every operation with 4 sizes, and every size is
the double of the one before, so we can see how the time grows.

The results agree with the table above:

- Adding at the front and deleting from the front become about 4 times
  slower every row in the array, because it must move all the elements.
  In the linked list they stay fast.
- Reading by position does not change in the array (O(1)) but it becomes
  2 times slower every row in the linked list (O(n)).
- Searching becomes 2 times slower every row in the two structures,
  because both of them must look at every element.

Adding at the end is too fast to measure exactly, so the numbers there
are very small and change between one run and another.

## Still missing

The report (2 to 3 pages, PDF) is not in this repository yet.
