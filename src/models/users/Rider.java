package models.users;

import models.ride.Location;
import utils.Logger;

public class Rider extends User {
    public Rider(String name, double rating, Location location) {
        super(name, rating, location);
    }

    @Override
    void showDisplay() {
        Logger.info(() -> "Rider: " + this.getName() + ". Rating: " + this.getRating());
    }

    @Override
    public void update(String message) {
        Logger.info(() -> "Rider received: " + message);
    }
}
