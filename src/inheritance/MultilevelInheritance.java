package inheritance;

public class MultilevelInheritance {
    public static void main(String[] args) {
        ElectricCar tesla = new ElectricCar();

        tesla.start();
        tesla.stop();

        tesla.drive();

        tesla.chargeBattery();
    }
}

class Vehicle {
    public void start() {
        System.out.println("Vehicle is starting...");
    }

    public void stop() {
        System.out.println("Vehicle is stopping...");
    }
}

class Car extends Vehicle {
    public void drive() {
        System.out.println("Car is driving...");
    }
}

class ElectricCar extends Car {
    public void chargeBattery() {
        System.out.println("ElectricCar is charging...");
    }
}





