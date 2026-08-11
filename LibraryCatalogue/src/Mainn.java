import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Mainn {

    static Scanner input = new Scanner(System.in);
    static List<LibraryItem> catalogue = new ArrayList<>();

    public static Book addBook() {

        Book book = new Book();

        IO.print("Enter title: ");
        book.setTitle(input.nextLine());

        IO.print("Enter author: ");
        book.setAuthor(input.nextLine());

        IO.print("Enter pages: ");
        book.setPages(input.nextInt());
        input.nextLine();

        IO.println("Added.");
        return book;
    }


    public static Magazine addMagazine() {

        Magazine magazine = new Magazine();

        IO.print("Enter name: ");
        magazine.setName(input.nextLine());

        IO.print("Enter issue number: ");
        magazine.setIssueNumber(input.nextInt());
        input.nextLine();

        IO.print("Enter month: ");
        magazine.setMonth(input.nextLine());

        System.out.println("Added.");
        return magazine;
    }

    public static void main(String[] args) {

        Book firstBook = new Book();
        firstBook.setTitle("Clean Code");
        firstBook.setAuthor("Robert Martin");
        firstBook.setPages(464);

        firstBook.printAllInfo();

        catalogue.add(firstBook);

        boolean exit = false;

        while (exit == false) {

            IO.println("\n--- LIBRARY MENU ---");
            IO.println("1. Add book");
            IO.println("2. Add magazine");
            IO.println("3. Print all");
            IO.println("4. Count");
            IO.println("5. Exit");

            IO.print("Choose: ");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                catalogue.add(addBook());

            } else if (choice == 2) {

                catalogue.add(addMagazine());

            } else if (choice == 3) {

                for (LibraryItem item : catalogue) {
                    item.printAllInfo();
                }

            } else if (choice == 4) {

                IO.println("Total items: " + catalogue.size());

            } else if (choice == 5) {

                exit = true;
                IO.println("Goodbye.");

            } else {

                IO.println("Invalid choice.");
            }
        }
    }
}