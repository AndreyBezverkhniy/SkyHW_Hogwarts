package application;

import application.vehicle.Bicycle;
import application.vehicle.Car;
import application.vehicle.Truck;
import application.vehicle.Transport;

public class Main {
    public static void main(String[] args) {
        Transport vehicles[] = new Transport[]{
                new Car("car1"),
                new Car("car2"),
                new Truck("truck1"),
                new Truck("truck2", 8),
                new Bicycle("bicycle1"),
                new Bicycle("bicycle2")
        };
        ServiceStation station = new ServiceStation();
        for (Transport transport : vehicles) {
            station.check(transport);
        }
    }
}