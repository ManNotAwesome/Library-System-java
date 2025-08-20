package src;
import java.util.Scanner;

public abstract class User {
    protected final String name;
    protected final int userId;

    protected User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    public String getName() { return name; }
    public int getUserId() { return userId; }

    // Abstraction + Polymorphism: each role implements its own menu/flow
    public abstract void runMenu(Library lib, Scanner sc);
}
