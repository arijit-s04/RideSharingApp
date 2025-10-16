package models.vehicles;

public class ACCarDecorator extends CarDecorator {
    public ACCarDecorator(Car car) {
        super(car);
    }

    @Override
    public double getBaseFare() {
        return decoratedCar.getBaseFare() + 25.0;
    }
    
}
