package java_lab.BOOKS;
import java.util.*;

class Book {
    int bookId;
    String title, author;
    double price;

    static int count = 0;

    Book(int id, String t, String a, double p) {
        bookId = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    void search(int id) {
        if (bookId == id)
            System.out.println("Book found: " + title);
        else
            System.out.println("Book not found");
    }

    void search(String t) {
        if (title.equalsIgnoreCase(t))
            System.out.println("Book found: " + title);
        else
            System.out.println("Book not found");
    }

    Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }
}

public class BOOKS {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        System.out.println("\nBook Details:");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        System.out.println("\nSearch by Book ID:");
        b1.search(101);

        System.out.println("\nSearch by Title:");
        b2.search("Python");

        System.out.println("\nCostlier Book:");
        Book result = b1.costlier(b2);
        result.display();

        System.out.println("\nTotal Books Created: " + Book.count);
    }
}
