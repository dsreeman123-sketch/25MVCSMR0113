package labPrograms.bookdriver01;


class Book {

    //Instance variable
    int bookId;
    String bookName;
    String author;
    double price;

    //1. Default constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }
    //2. parameterized constructor
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;

    }
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //Display method
    void display() {
        System.out.println("Book ID :" + bookId);
        System.out.println("Book name:" + bookName);
        System.out.println("Author :" + author);
        System.out.println("Price:" + price);
    }

}

public class BookDriver {
    public static void main(String[] args) {

        //1.calling Defult constructor
        Book b1 = new Book();

        //2. calling parameterized constructor ( 4 parameter)
        Book b2 = new Book(102,"Java Programming", "James Gosling", 658.50);

        //3. calling overloaded constructor ( 2 parameter)
        Book b3 = new Book(103, "python programming");

        //4. calling overloaded constructor ( 3 parameter)
        Book b4 = new Book(104, "Effective Java", "james Gosling");

        //Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }

}

