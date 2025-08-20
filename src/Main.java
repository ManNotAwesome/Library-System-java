package src;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.seed();

        // Two demo users (you can change names/ids)
        Student student = new Student("Tej", 101);
        Librarian librarian = new Librarian("Admin", 1);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n====== Library System ======");
            System.out.println("1) Login as Student");
            System.out.println("2) Login as Librarian");
            System.out.println("3) Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> student.runMenu(lib, sc);
                case "2" -> librarian.runMenu(lib, sc);
                case "3" -> { 
                    System.out.println("Bye!"); 
                    return; 
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
