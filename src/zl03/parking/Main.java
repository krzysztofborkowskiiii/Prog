package zl03.parking;

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("Audi", "A4", 2019);
        Car car2 = new Car(car1);
        car1.drive(100);
        car2.drive(150);
        System.out.println(Car.getTotalCars());

    }
}
