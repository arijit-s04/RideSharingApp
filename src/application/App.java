package application;

import models.ride.Journey;
import models.ride.Location;
import models.users.Customer;
import models.users.User;
import notification.EmailNotification;
import notification.NotificationServiceCollection;
import notification.PushNotification;
import services.IRideMatchingService;
import services.StandardRideMatchingService;
import strategy.fare.IFareStrategy;
import strategy.fare.LuxuryFareStrategy;
import strategy.fare.SharedFareStrategy;
import strategy.fare.StandardFareStrategy;

public class App {
    public static void main(String[] args) {
        User cust1 = new Customer("Customer 1", 5, Location.of(0, 0));
        User cust2 = new Customer("Customer 2", 5, Location.of(6, 0));
        User cust3 = new Customer("Customer 3", 5, Location.of(1, 3));

        NotificationServiceCollection serviceCollection = new NotificationServiceCollection();
        serviceCollection.add(new EmailNotification());
        serviceCollection.add(new PushNotification());

        IRideMatchingService rideMatchingService = new StandardRideMatchingService(serviceCollection);
        IFareStrategy standardFareStrategy = new StandardFareStrategy();
        IFareStrategy luxuryFareStrategy = new LuxuryFareStrategy();
        IFareStrategy sharedFareStrategy = new SharedFareStrategy();
        
        Journey ride1 = rideMatchingService.findRide(cust1, Location.of(0, 2), standardFareStrategy);
        Journey ride2 = rideMatchingService.findRide(cust2, Location.of(6, 2), luxuryFareStrategy);
        Journey ride3 = rideMatchingService.findRide(cust3, Location.of(3, 1), sharedFareStrategy);

        assert ride3 == null;

        rideMatchingService.startRide(ride1);
        rideMatchingService.startRide(ride2);

        rideMatchingService.endRide(ride1);
        rideMatchingService.endRide(ride2);

        ride3 = rideMatchingService.findRide(cust3, Location.of(3, 1), sharedFareStrategy);
        assert ride3 != null;
    }
}
