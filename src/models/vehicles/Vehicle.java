package models.vehicles;

public abstract class Vehicle {
    private String name;
    private String registrationNumber;

    protected Vehicle(String name, String registrationNumber) {
        this.name = name;
        this.registrationNumber = registrationNumber;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
    public abstract double getBaseFare();
    public abstract int getNumberOfSeats();
}
