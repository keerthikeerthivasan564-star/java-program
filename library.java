
class LibraryItem {
    int id, year;
    String title;

    static int count = 0;

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;

    Book(int id, String title, int year, String author) {
        super(id, title, year);
        this.author = author;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    boolean restricted;

    ReferenceBook(int id, String title, int year,
                  String author, boolean restricted) {
        super(id, title, year, author);
        this.restricted = restricted;
    }

    double lateFee(int days) {
        if (restricted)
            return 0;
        return days * 2;
    }
}

class Magazine extends LibraryItem {
    String publisher;

    Magazine(int id, String title, int year, String publisher) {
        super(id, title, year);
        this.publisher = publisher;
    }

    void display() {
        super.display();
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days;
    }
}

public class Main {
    public static void main(String[] args) {

        LibraryItem[] items = {
            new Book(1, "Java", 2024, "James"),
            new ReferenceBook(2, "Cyber Security",
                2025, "John", true),
            new Magazine(3, "Technology", 2026, "ABC")
        };

        for (LibraryItem i : items) {
            i.display();
            System.out.println("Late Fee: " + i.lateFee(5));
            System.out.println("----------------");
        }

        System.out.println("Total Items: " + LibraryItem.count);
    }
}
