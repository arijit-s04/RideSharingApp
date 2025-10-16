package strategy.fare;

import models.ride.Journey;
import models.vehicles.Vehicle;

public class LuxuryFareStrategy  implements IFareStrategy {

    @Override
    public double calculateFare(Journey ride, Vehicle vehicle) {
        double costingFactor = 1.55;

        double dist = ride.getDistance();

        return vehicle.getBaseFare() + costingFactor * dist * vehicle.getNumberOfSeats() + 100.0;
    }
    
}