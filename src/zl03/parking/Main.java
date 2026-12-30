package zl03.parking;


public class Main {
    public static void main(String[] args) {
        Car toyota = new Car("Toyota", "LandCruiser", 2023);
        Car toyota2 = new Car(toyota);
        Car toyota3 = new Car("Toyota", "Corolla", 2024);
        toyota3.setMileage(98000);
        toyota.drive(0).drive(100);
        toyota2.drive(150);
        toyota3.drive(100);
        System.out.println(toyota.getDescription());
        System.out.println(toyota2.getDescription());
        System.out.println(toyota3.getDescription());
        System.out.println(Car.getTotalCars());

    }
}
