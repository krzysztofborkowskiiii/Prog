package zl03.parking;

public class Storage {
    public static void main(String[] args) {
            Car toyota = new Car("Toyota", "LandCruiser", 2025);
            Car toyota2 = new Car(toyota);
            Car toyota3 = new Car("Toyota", "Corolla", 2024);
            Car toyota4 = new Car("Toyota", "RAV4", 2013);
            toyota3.setMileage(8000);
            toyota4.setMileage(140000);
            toyota.drive(0).drive(100);
            toyota2.drive(150).drive(500);
            toyota3.drive(100);
            toyota3.drive(50).drive(150).drive(500);
            System.out.println(toyota.getDescription());
            System.out.println(toyota2.getDescription());
            System.out.println(toyota3.getDescription());
            System.out.println(toyota4.getDescription());
            System.out.println(Car.getTotalCars());


        }
}
