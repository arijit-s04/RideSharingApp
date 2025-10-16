package models.vehicles;

public class Auto extends Vehicle {
    private static final double BASE_FARE = 45.0;

    public Auto(String name, String registrationNumber) {
        super(name, registrationNumber);
    }

    @Override
    public double getBaseFare() {
        return BASE_FARE;
    }

    @Override
    public int getNumberOfSeats() {
        return 3;
    }
    
}
