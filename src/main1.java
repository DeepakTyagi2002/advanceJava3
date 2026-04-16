
class Vehicle {
    int speed;

    Vehicle(int speed) {
        this.speed = speed;
    }
}

class Car extends Vehicle {
    String brand;

    Car(int speed, String brand) {
        super(speed);
        this.brand = brand;
    }

    void display() {
        System.out.println("Speed: " + speed);
        System.out.println("Brand: " + brand);
    }
}

public class main1 {
    public static void main(String[] args) {
        Car c = new Car(120, "Toyota");
        c.display();
    }
}