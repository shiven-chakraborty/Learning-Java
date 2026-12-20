class Vehicle {
    String brand = "Tata";

    void start() {
        System.out.println("Vehicle is starting...");
    }
}


class Car extends Vehicle {
    int wheels = 4;

    void drive() {
        System.out.println(brand + " car is driving on " + wheels + " wheels.");
    }
}


class ElectricCar extends Car {
    int batteryCapacity = 40; 

    void charge() {
        System.out.println("Charging the " + batteryCapacity + " kWh battery of " + brand + ".");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        ElectricCar myCar = new ElectricCar();

        myCar.start();  // From Vehicle class
        myCar.drive();  // From Car class
        myCar.charge(); // From ElectricCar class
    }
}
