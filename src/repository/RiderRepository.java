package repository;

import java.util.ArrayList;
import java.util.List;

import models.ride.Location;
import models.ride.Ride;
import models.users.Rider;
import models.vehicles.ACCarDecorator;
import models.vehicles.Auto;
import models.vehicles.Car;

public class RiderRepository { // NOSONAR
    private List<Ride> riders;
    private static RiderRepository instance;
    
    private RiderRepository(){
        riders = new ArrayList<>();
    }

    private static void initiate() {
        if(instance == null) return;

        instance.riders.add(
            new Ride(new Rider("Rider 1", 4, Location.of(0, 2)), 
            new Auto("Bajaj Auto", "BH1234")
        ));
        Car acCar = new Car("DZire", "BH8744");
        instance.riders.add(
            new Ride(new Rider("Rider 2", 4, Location.of(6, 2)), 
            new ACCarDecorator(acCar)
        ));
    }

    public static RiderRepository getInstance() {
        if(instance == null) {
            instance = new RiderRepository();
            initiate();
        }
        return instance;
    }

    public List<Ride> getRiders() {
        return riders;
    }

}
