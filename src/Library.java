package src;
import java.util.*;

public class Library {
    // Book storage (id -> Book)
    private final Map<Integer, Book> books = new HashMap<>();
    // Borrow state (userId -> list of bookIds)
    private final Map<Integer, List<Integer>> borrowedByUser = new HashMap<>();

    public boolean addBook(Book book) {
        if (books.containsKey(book.getId())) return false;
        books.put(book.getId(), book);
        return true;
    }

    public boolean removeBook(int id) {
        Book b = books.get(id);
        if (b == null) return false;
        if (!b.isAvailable()) return false; // block removal if borrowed
        books.remove(id);
        return true;
    }

    public void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        books.values().stream()
                .sorted(Comparator.comparingInt(Book::getId))
                .forEach(System.out::println);
    }

    public boolean borrowBook(int userId, int bookId, int cap) {
        Book b = books.get(bookId);
        if (b == null || !b.isAvailable()) return false;

        List<Integer> mine = borrowedByUser.computeIfAbsent(userId, k -> new ArrayList<>());
        if (mine.size() >= cap) return false;

        b.setAvailable(false);
        mine.add(bookId);
        return true;
    }

    public boolean returnBook(int userId, int bookId) {
        Book b = books.get(bookId);
        List<Integer> mine = borrowedByUser.getOrDefault(userId, Collections.emptyList());
        if (b == null || !mine.contains(bookId)) return false;

        // mutate a copy if needed
        mine.remove((Integer) bookId);
        b.setAvailable(true);
        return true;
    }

    public List<Book> listBorrowedBy(int userId) {
        List<Integer> ids = borrowedByUser.getOrDefault(userId, Collections.emptyList());
        List<Book> result = new ArrayList<>();
        for (int id : ids) {
            Book b = books.get(id);
            if (b != null) result.add(b);
        }
        return result;
    }

    // Seed some demo data
    public void seed() {
        addBook(new Book(1, "1984", "George Orwell"));
        addBook(new Book(2, "Clean Code", "Robert C. Martin"));
        addBook(new Book(3, "Effective Java", "Joshua Bloch"));
        addBook(new Book(4, "Design Patterns", "GoF"));
    }
}
