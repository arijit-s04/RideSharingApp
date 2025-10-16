package models.vehicles;

public abstract class CarDecorator extends Car {
    protected Vehicle decoratedCar;

    protected CarDecorator(Vehicle car) {
        super(car.getName(), car.getRegistrationNumber());
        this.decoratedCar = car;
    }

    @Override
    public int getNumberOfSeats() {
        return decoratedCar.getNumberOfSeats();
    }

    @Override
    public double getBaseFare() {
        return decoratedCar.getBaseFare();
    }
    
}
