public class Electronics extends Product {
    private int warrantyMonth;

    Electronics(String name, double price, String category, int warrantyMonth) {
        super(name, price, category);
        this.warrantyMonth = warrantyMonth;
    }

    public int getWarrantyMonth() {
        return warrantyMonth;
    }

    public void setWarrantyMonth(int warrantyMonth) {
        this.warrantyMonth = warrantyMonth;
    }

    @Override
    public void getDescription() {
        System.out.println("Your product: " + getName() + ". Price: " + getPrice() + "zł. Category of the product: "
                + getCategory() + ". Warranty " + getWarrantyMonth() + " months.");
    }
}


