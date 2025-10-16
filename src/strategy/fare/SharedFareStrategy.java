package strategy.fare;

import models.ride.Journey;
import models.vehicles.Vehicle;

public class SharedFareStrategy implements IFareStrategy {

    @Override
    public double calculateFare(Journey ride, Vehicle vehicle) {
        double costingFactor = 1.15;

        double dist = ride.getDistance();

        return vehicle.getBaseFare() + costingFactor * dist * vehicle.getNumberOfSeats();
    }
    
}