package zl03.parking;

public class Main {
    public static void main(String[] args) {
        Car toyota = new Car("Toyota", "LandCruiser", 2023);
        Car toyota2 = new Car(toyota);
        toyota.drive(100);
        toyota2.drive(150);
        System.out.println(Car.getTotalCars());

    }
}
