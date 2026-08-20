/**
 * Stores the information of one passenger.
 *
 * @author Group
 * @version Phase 1
 */
public class Passenger {

    /** Passport number of the passenger. */
    private String passportNumber;
    /** Name of the passenger. */
    private String name;
    /** Age of the passenger. */
    private int age;
    /** Nationality of the passenger. */
    private String nationality;
    /** Flight number the passenger is travelling on. */
    private String flightNumber;
    /** Travel class: First, Business or Economy. */
    private String travelClass;

    /**
     * Empty constructor.
     */
    public Passenger() {
    }

    /**
     * Constructor with all the passenger data.
     *
     * @param passportNumber the passport number
     * @param name the passenger name
     * @param age the passenger age
     * @param nationality the passenger nationality
     * @param flightNumber the flight number
     * @param travelClass the travel class
     */
    public Passenger(String passportNumber, String name, int age,
                     String nationality, String flightNumber, String travelClass) {
        this.passportNumber = passportNumber;
        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.flightNumber = flightNumber;
        this.travelClass = travelClass;
    }

    /**
     * Returns the passport number.
     *
     * @return the passport number
     */
    public String getPassportNumber() {
        return passportNumber;
    }

    /**
     * Sets the passport number.
     *
     * @param passportNumber the new passport number
     */
    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    /**
     * Returns the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the age.
     *
     * @return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the age.
     *
     * @param age the new age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Returns the nationality.
     *
     * @return the nationality
     */
    public String getNationality() {
        return nationality;
    }

    /**
     * Sets the nationality.
     *
     * @param nationality the new nationality
     */
    public void setNationality(String nationality) {
        this.nationality = nationality;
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
     * Returns the travel class.
     *
     * @return the travel class
     */
    public String getTravelClass() {
        return travelClass;
    }

    /**
     * Sets the travel class.
     *
     * @param travelClass the new travel class
     */
    public void setTravelClass(String travelClass) {
        this.travelClass = travelClass;
    }

    /**
     * Returns the passenger data as one line of text.
     *
     * @return the passenger as a string
     */
    public String toString() {
        return passportNumber + "\t" + name + "\t" + age + "\t"
                + nationality + "\t" + flightNumber + "\t" + travelClass;
    }
}
