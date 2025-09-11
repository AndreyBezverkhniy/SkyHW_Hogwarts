package application;

import application.vehicle.Bicycle;
import application.vehicle.Car;
import application.vehicle.Truck;
import application.vehicle.Vehicle;

public class ServiceStation {
    private void checkBasics(Vehicle vehicle) {
        System.out.println("Обслуживаем " + vehicle.modelName);
        for (int i = 0; i < vehicle.wheelsCount; i++) {
            vehicle.updateTyre();
        }
    }

    public void check(Car car) {
        if (car == null) {
            return;
        }
        checkBasics(car);
        car.checkEngine();
    }

    public void check(Truck truck) {
        if (truck == null) {
            return;
        }
        checkBasics(truck);
        truck.checkEngine();
        truck.checkTrailer();
    }

    public void check(Bicycle bicycle) {
        if (bicycle == null) {
            return;
        }
        checkBasics(bicycle);
    }
}
