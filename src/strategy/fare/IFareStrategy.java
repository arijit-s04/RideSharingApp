package strategy.fare;

import models.ride.Journey;
import models.vehicles.Vehicle;

public interface IFareStrategy {
    double calculateFare(Journey journey, Vehicle vehicle);
}
