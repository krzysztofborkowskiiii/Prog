import java.util.Scanner;

public class Shop {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.println("Wprowadz swoje imię: ");
            String firstName = scan.nextLine();
            System.out.println("Wprowadz swój wiek: ");
            int age = scan.nextInt();
            String shopName = "Stonka";
            System.out.println("Witaj " + firstName + " w " + shopName + "!" + " Twój wiek to: " + age + ".");

        }


}

