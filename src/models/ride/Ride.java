package models.ride;

import models.users.User;
import models.vehicles.Vehicle;

public class Ride {
    private User rider;
    private Vehicle vehicle;
    private boolean isAvailable = true;
    
    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public Ride(User rider, Vehicle vehicle) {
        this.rider = rider;
        this.vehicle = vehicle;
    }

    public User getRider() {
        return rider;
    }

    public void setRider(User rider) {
        this.rider = rider;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

}
