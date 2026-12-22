import java.util.Scanner;

public class Shop {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Wprowadź swoje imię: ");
        String firstName = scan.nextLine();
        System.out.println("Wprowadź swój wiek: ");
        int age = scan.nextInt();
        String shopName = "Stonka";
        System.out.println("Witaj " + firstName + " w " + shopName + "!" + " Twój wiek to: " + age + ".");

        String[] products = {"Chleb", "Mleko", "Piwo", "Ser"};
        double[] prices = {4.50, 3.20, 6.00, 12.90};

        Scanner scanner = new Scanner(System.in);
        int[] quantity = new int[products.length];

        double totalSum = 0.0;

        for (int i = 0; i < products.length; i++) {
            System.out.print("Podaj ile '" + products[i] + "' w cenie " + prices[i] + " zł/szt potrzebujesz: ");
            quantity[i] = scanner.nextInt();
        }
        for (int i = 0; i < products.length; i++) {
            if (quantity[i] > 0) {
                double itemTotal = Calculator.multiply(prices[i], quantity[i]);
                totalSum = Calculator.add(totalSum, itemTotal);
                System.out.println(products[i] + " " + quantity[i] + " szt x " + prices[i] + " zł = "
                        + totalSum + "zł");

                if (age < 18 && products[i].equalsIgnoreCase("Piwo")) {
                    System.out.println("Masz poniżej 18 lat – pomijam produkt: " + products[i]);
                    continue;
                }
            }
        }
        System.out.println("SUMA: " + totalSum + "zł");


        if (totalSum > 100.0) {
            double Discount = Calculator.multiply(totalSum, 0.10);
            double finalSum = Calculator.subtract(totalSum, Discount);
            System.out.println("Kwota przed rabatem: " + totalSum + "zł. Kwota po rabacie 10%: " + finalSum + "zł.");
        }

    }
}





