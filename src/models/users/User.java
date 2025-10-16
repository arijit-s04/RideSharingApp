package models.users;

import models.ride.Location;
import notification.ISubscriber;

public abstract class User implements ISubscriber {
    private String name;
    private double rating;
    private Location location;

    protected User(String name, double rating, Location location) {
        this.name = name;
        this.rating = rating;
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    abstract void showDisplay();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
