package services;

import models.ride.Journey;
import models.ride.Location;
import models.users.User;
import strategy.fare.IFareStrategy;

public interface IRideMatchingService {
    public Journey findRide(User customer, Location destination, IFareStrategy fareStrategy);
    public void startRide(Journey journey);
    public double endRide(Journey journey);
}
