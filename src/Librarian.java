package src;
import java.util.Scanner;

public class Librarian extends User {
    public Librarian(String name, int userId) {
        super(name, userId);
    }

    @Override
    public void runMenu(Library lib, Scanner sc) {
        while (true) {
            System.out.println("\n--- Librarian Menu (" + name + ") ---");
            System.out.println("1) View all books");
            System.out.println("2) Add a book");
            System.out.println("3) Remove a book");
            System.out.println("4) Back to role selection");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> lib.showBooks();
                case "2" -> {
                    System.out.print("Enter new book id: ");
                    int id = parseInt(sc.nextLine());
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    boolean ok = lib.addBook(new Book(id, title, author));
                    System.out.println(ok ? "Book added." : "Book id already exists.");
                }
                case "3" -> {
                    System.out.print("Enter book id to remove: ");
                    int id = parseInt(sc.nextLine());
                    boolean ok = lib.removeBook(id);
                    System.out.println(ok ? "Book removed." : "Book not found or currently borrowed.");
                }
                case "4" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private int parseInt(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return -1; }
    }
}
