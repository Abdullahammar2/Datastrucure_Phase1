/**
 * Stores the information of one flight.
 *
 * @author Group
 * @version Phase 1
 */
public class Flight {

    /** Flight number. */
    private String flightNumber;

    /** City the flight leaves from. */
    private String departureCity;

    /** City the flight goes to. */
    private String arrivalCity;

    /** Departure time written as HH:MM. */
    private String departureTime;

    /** Status of the flight, for example Scheduled or Delayed. */
    private String status;

    /**
     * Empty constructor.
     */
    public Flight() {
    }

    /**
     * Constructor with all the flight data.
     *
     * @param flightNumber the flight number
     * @param departureCity the departure city
     * @param arrivalCity the arrival city
     * @param departureTime the departure time
     * @param status the flight status
     */
    public Flight(String flightNumber, String departureCity, String arrivalCity,
                  String departureTime, String status) {
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureTime = departureTime;
        this.status = status;
    }

    /**
     * Returns the flight number.
     *
     * @return the flight number
     */
    public String getFlightNumber() {
        return flightNumber;
    }

    /**
     * Sets the flight number.
     *
     * @param flightNumber the new flight number
     */
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    /**
     * Returns the departure city.
     *
     * @return the departure city
     */
    public String getDepartureCity() {
        return departureCity;
    }

    /**
     * Sets the departure city.
     *
     * @param departureCity the new departure city
     */
    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }

    /**
     * Returns the arrival city.
     *
     * @return the arrival city
     */
    public String getArrivalCity() {
        return arrivalCity;
    }

    /**
     * Sets the arrival city.
     *
     * @param arrivalCity the new arrival city
     */
    public void setArrivalCity(String arrivalCity) {
        this.arrivalCity = arrivalCity;
    }

    /**
     * Returns the departure time.
     *
     * @return the departure time
     */
    public String getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the departure time.
     *
     * @param departureTime the new departure time
     */
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Returns the flight status.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the flight status.
     *
     * @param status the new status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Returns the flight data as one line of text.
     *
     * @return the flight as a string
     */
    public String toString() {
        return flightNumber + "\t" + departureCity + "\t" + arrivalCity
                + "\t" + departureTime + "\t" + status;
    }
}
