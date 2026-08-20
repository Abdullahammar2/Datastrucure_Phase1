public class Passengers {
    private String passPortNumber;
    private String name;

    public Passengers() {
    }

    public Passengers(String passPortNumber, String name) {
        this.passPortNumber = passPortNumber;
        this.name = name;
    }

    public String getPassPortNumber() {
        return passPortNumber;
    }

    public void setPassPortNumber(String passPortNumber) {
        this.passPortNumber = passPortNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Passengers{" +
                "passPortNumber='" + passPortNumber + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}