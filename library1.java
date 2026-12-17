
class Book {
    String ISBN;
    String title;
    String author;

    static int bookCount;

    static {
        bookCount = 0;
        System.out.println("Library System Ready!");
    }

    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        bookCount++;
    }

    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

class Main {
    public static void main(String[] args) {

        Book b1 = new Book("101", "Java", "James");
        Book b2 = new Book("102", "Python", "Guido");
        Book b3 = new Book("103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Total Books: " + Book.bookCount);
    }
}
