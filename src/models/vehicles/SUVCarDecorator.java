package models.vehicles;

public class SUVCarDecorator extends CarDecorator {

    public SUVCarDecorator(Car car) {
        super(car);
    }

    @Override
    public double getBaseFare() {
        return decoratedCar.getBaseFare() + 35.0;
    }

    @Override
    public int getNumberOfSeats() {
        return decoratedCar.getNumberOfSeats() + 3;
    }

}