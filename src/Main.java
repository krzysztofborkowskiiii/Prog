//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Product[] products = {new Product("PANASONIC", 1000, "TV")};
        for (Product p : products) {
            p.getDescription();
        }

        Product[] products1 = {new Product("Chair", 250, "Furnitures"),
                new Electronics("Apple", 6359, "Notebook", 24)};
        for (Product p1 : products1) {
            p1.getDescription();
        }


        Product[] products2 = {new FoodProduct("Carrot", 2, "Vegetables",
                LocalDate.of(2026, 12, 31)),
                new Electronics("Samsung", 1259, "Hifi", 24)};
        for (Product p2 : products2) {
            p2.getDescription();
        }
    }

}


