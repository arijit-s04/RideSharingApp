package models.vehicles;

public class Bike extends Vehicle {
    private static final double BASE_FARE = 35.0;

    public Bike(String name, String registrationNumber) {
        super(name, registrationNumber);
    }

    @Override
    public double getBaseFare() {
        return BASE_FARE;
    }

    @Override
    public int getNumberOfSeats() {
        return 1;
    }
    
}
