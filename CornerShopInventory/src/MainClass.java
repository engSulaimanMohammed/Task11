import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class MainClass {

    static Scanner input = new Scanner(System.in);
    static List<Sellable> stock = new ArrayList<>();


    public static Product addProduct() {

        IO.print("Enter product name: ");
        String name = input.nextLine();

        IO.print("Enter price: ");
        double price = input.nextDouble();

        IO.print("Enter quantity: ");
        int quantity = input.nextInt();
        input.nextLine();

        Product product = new Product(name, price, quantity);

        IO.println("Added.");

        return product;
    }

    public static Service addService() {

        IO.print("Enter service name: ");
        String name = input.nextLine();

        IO.print("Enter price: ");
        double price = input.nextDouble();

        IO.print("Enter minutes: ");
        int minutes = input.nextInt();
        input.nextLine();

        Service service = new Service();

        service.setName(name);
        service.setPrice(price);
        service.setMinutes(minutes);

        IO.println("Added.");

        return service;
    }

    public static void runMenu() {

        Product firstProduct =
                new Product("Rice 5kg", -5, 12);

        firstProduct.printAllInfo();

        stock.add(firstProduct);

        boolean exit = false;

        while (exit == false) {

            IO.println("\n--- SHOP MENU ---");
            IO.println("1. Add product");
            IO.println("2. Add service");
            IO.println("3. Print stock");
            IO.println("4. Total value");
            IO.println("5. Exit");

            IO.print("Choose: ");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                stock.add(addProduct());

            } else if (choice == 2) {

                stock.add(addService());

            } else if (choice == 3) {

                for (Sellable item : stock) {
                    item.printAllInfo();
                }

            } else if (choice == 4) {

                double total = 0;

                for (Sellable item : stock) {
                    total += item.getPrice();
                }

                System.out.printf("Total value of stock: %.2f OMR%n", total);

            } else if (choice == 5) {

                exit = true;
                System.out.println("Goodbye.");
            }
        }
    }

    public static void main(String[] args) {
        runMenu();
    }
}


