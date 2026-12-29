package zl03.parking;

public class Car {
    private final String brand;
    private final String model;
    private final int year;
    private double mileage;
    private static int totalCars;

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        totalCars++;
    }

    public Car(Car car2) {
        this(car2.brand, car2.model, car2.year);
        this.mileage = car2.mileage;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {

        return model;
    }

    public int getYear() {

        return year;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {

        this.mileage = mileage;
    }
public void drive(double km) {
        this.mileage = this.mileage + km;
        System.out.println(getBrand() + " " + getModel() + " przejechano " + km + " km.");
}
public static int getTotalCars() {
        return totalCars;
}
}
