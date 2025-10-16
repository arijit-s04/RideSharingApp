package models.ride;

import java.util.Iterator;

import models.users.User;
import notification.INotificationService;
import notification.IProvider;
import notification.NotificationServiceCollection;
import strategy.fare.IFareStrategy;

public class Journey implements IProvider {
    private User customer;
    private Ride ride;
    private Location destination;
    private Status status;
    private IFareStrategy fareStrategy;
    
    public Journey(User customer, Ride ride, Location destination, IFareStrategy fareStrategy) {
        this.customer = customer;
        this.ride = ride;
        this.destination = destination;
        this.status = Status.RIDER_ON_WAY;
        this.fareStrategy = fareStrategy;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public Ride getRide() {
        return ride;
    }

    public void setRide(Ride rider) {
        this.ride = rider;
    }

    public Location getDestination() {
        return destination;
    }

    public void setDestination(Location destination) {
        this.destination = destination;
    }

    public double getDistance() {
        return customer.getLocation().getDistanceFrom(destination);
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void initiate(NotificationServiceCollection notifyServices) {
        ride.setAvailable(false);
        setStatus(Status.RIDER_ON_WAY);
        String message = "Rider " + ride.getRider().getName() + " is on their way to pick " + customer.getName();
        informSubs(message, notifyServices);
    }

    public void start(NotificationServiceCollection notifyServices) {
        setStatus(Status.RIDE_STARTED);
        String message = "Journey started for " + customer.getName() + " and " + ride.getRider().getName();
        informSubs(message, notifyServices);
    }

    public void end(NotificationServiceCollection notifyServices) {
        setStatus(Status.RIDE_COMPLETED);
        ride.setAvailable(true);
        ride.getRider().setLocation(destination);
        String message = "Journey completed for " + customer.getName() + " and " + ride.getRider().getName();
        informSubs(message, notifyServices);
    }

    public double calculateFare() {
        return fareStrategy.calculateFare(this, ride.getVehicle());
    }

    @Override
    public void informSubs(String message, NotificationServiceCollection services) {
        Iterator<INotificationService> iterator = services.iterator();
        while(iterator.hasNext()) {
            iterator.next().notify(message, customer, ride.getRider());
        }
    }

}
