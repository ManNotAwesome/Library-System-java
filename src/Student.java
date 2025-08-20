package src;
import java.util.List;
import java.util.Scanner;

public class Student extends User {
    private static final int MAX_BORROW = 3;

    public Student(String name, int userId) {
        super(name, userId);
    }

    @Override
    public void runMenu(Library lib, Scanner sc) {
        while (true) {
            System.out.println("\n--- Student Menu (" + name + ") ---");
            System.out.println("1) View all books");
            System.out.println("2) Borrow a book");
            System.out.println("3) Return a book");
            System.out.println("4) My borrowed books");
            System.out.println("5) Back to role selection");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> lib.showBooks();
                case "2" -> {
                    System.out.print("Enter book id to borrow: ");
                    int id = parseInt(sc.nextLine());
                    boolean ok = lib.borrowBook(userId, id, MAX_BORROW);
                    System.out.println(ok ? "Borrowed." : "Cannot borrow (unavailable or limit reached).");
                }
                case "3" -> {
                    System.out.print("Enter book id to return: ");
                    int id = parseInt(sc.nextLine());
                    boolean ok = lib.returnBook(userId, id);
                    System.out.println(ok ? "Returned." : "You don’t have this book.");
                }
                case "4" -> {
                    List<Book> mine = lib.listBorrowedBy(userId);
                    if (mine.isEmpty()) System.out.println("No books borrowed.");
                    else mine.forEach(System.out::println);
                }
                case "5" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private int parseInt(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return -1; }
    }
}
