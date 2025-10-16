package models.users;

import models.ride.Location;
import utils.Logger;

public class Customer extends User {
    public Customer(String name, double rating, Location location) {
        super(name, rating, location);
    }

    @Override
    void showDisplay() {
        Logger.info(() -> "Customer: " + this.getName() + ". Rating: " + this.getRating());
    }

    @Override
    public void update(String message) {
        Logger.info(() -> "Customer received: " + message);
    }
}
