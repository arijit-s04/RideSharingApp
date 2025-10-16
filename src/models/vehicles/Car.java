package models.vehicles;

public class Car extends Vehicle {
    private static final double BASE_FARE = 70.0;
    int numberOfSeats = 4;

    public Car(String name, String registrationNumber) {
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
