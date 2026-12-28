import java.time.LocalDate;


class FoodProduct extends Product {
    LocalDate expireDate;

    FoodProduct(String name, double price, String category, LocalDate expireDate) {
        super(name, price, category);
        this.expireDate = expireDate;

    }

    @Override
    public void getDescription() {
        System.out.println("Your product: " + getName() + ". Price: " + getPrice() + "zł. Category of the product: "
                + getCategory() + " Expire date: " + expireDate);
    }
}

