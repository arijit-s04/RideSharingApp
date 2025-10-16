package services;

import java.util.List;

import models.ride.Journey;
import models.ride.Location;
import models.ride.Ride;
import models.users.User;
import notification.NotificationServiceCollection;
import repository.RiderRepository;
import strategy.fare.IFareStrategy;
import utils.Logger;

public class StandardRideMatchingService implements IRideMatchingService {
    private NotificationServiceCollection services;

    public StandardRideMatchingService(NotificationServiceCollection services) {
        this.services = services;
    }

    private RiderRepository getRiderRepository() {
        return RiderRepository.getInstance();
    }

    @Override
    public Journey findRide(User customer, Location destination, IFareStrategy fareStrategy) {
        List<Ride> riders = getRiderRepository().getRiders();
        double minDis = 1e6;
        Ride nearestRide = null;
        for(Ride ride : riders) {
            if(ride.isAvailable() && ride.getRider().getLocation().getDistanceFrom(customer.getLocation()) < minDis) {
                nearestRide = ride;
                minDis = ride.getRider().getLocation().getDistanceFrom(customer.getLocation());
            }
        }

        if(nearestRide == null) {
            Logger.info(() -> "No riders available for " + customer.getName());
            return null;
        }

        Journey journey = new Journey(customer, nearestRide, destination, fareStrategy);
        journey.initiate(services);
        
        Logger.info("Journey initiated for " + customer.getName() + " with rider " + nearestRide.getRider().getName()); // NOSONAR

        return journey;
    }

    @Override
    public void startRide(Journey journey) {
        Logger.info(() -> "Journey started for " + journey.getCustomer().getName() + " with rider " + journey.getRide().getRider().getName());
        journey.start(services);
    }

    @Override
    public double endRide(Journey journey) {
        Logger.info(() -> "Journey completed for " + journey.getCustomer().getName() + " with rider " + journey.getRide().getRider().getName());
        double calculateFare = journey.calculateFare();
        journey.end(services);

        return calculateFare;
    }
    
}
