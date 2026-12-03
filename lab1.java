
class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int count = 0;

    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
        System.out.println();
    }

    void search(int id) {
        if (bookID == id) {
            System.out.println("Book found by ID:");
            display();
        }
    }

    void search(String name) {
        if (title.equalsIgnoreCase(name)) {
            System.out.println("Book found by Title:");
            display();
        }
    }

    Book costlierBook(Book b) {
        if (price >= b.price) {
            return this;
        } else {
            return b;
        }
    }
}

class BookMain {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James", 550);
        Book b2 = new Book(102, "C", "Dennis", 450);
        Book b3 = new Book(103, "DS", "Allen", 600);

        System.out.println("Book Details:");
        b1.display();
        b2.display();
        b3.display();

        System.out.println("Searching by Book ID:");
        b1.search(101);

        System.out.println("Searching by Title:");
        b2.search("C");

        System.out.println("Costlier Book:");

        Book costly = b1.costlierBook(b2);
        costly = costly.costlierBook(b3);
        costly.display();

        System.out.println("Total Books Created: " + Book.count);
    }
}
