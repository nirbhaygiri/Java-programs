// Base class
class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void start() {
        System.out.println(brand + " is starting...");
    }
}

// Derived class inherits from Vehicle
class Car extends Vehicle {
    int doors;

    Car(String brand, int doors) {
        super(brand); // call the parent constructor
        this.doors = doors;
    }

    void honk() {
        System.out.println("Beep beep!");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 4);

        car.start(); // inherited from Vehicle
        car.honk();  // defined in Car
        System.out.println("Doors: " + car.doors);
    }
}
