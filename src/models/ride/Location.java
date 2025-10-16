package models.ride;

public class Location {
    private int x;
    private int y;
    private Location(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }

    public static Location of(int x, int y) {
        return new Location(x, y);
    }

    public double getDistanceFrom(Location loc) {
        return Math.sqrt((loc.getX() - x)*(loc.getX() - x)*1.0 + (loc.getY() - y)*(loc.getY() - y));
    }
}
