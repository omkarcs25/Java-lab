package lab_files;


class Book {
    // Data members
    private String name;
    private String author;
    private double price;
    private int numPages;

    // Constructor to initialize book details
    public Book(String name, String author, double price, int numPages) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.numPages = numPages;
    }

    // toString method to display book details
    public String toString() {
        return "Book Name: " + name +
               "\nAuthor: " + author +
               "\nPrice: Rs. " + price +
               "\nNumber of Pages: " + numPages;
    }
}

public class bookDemo {
    public static void main(String[] args) {
        // Creating book objects
        Book book1 = new Book("The Alchemist", "Paulo Coelho", 499.50, 208);
        Book book2 = new Book("Wings of Fire", "A.P.J. Abdul Kalam", 350.00, 180);
        Book book3 = new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", 599.00, 320);

        // Displaying book details using toString()
        System.out.println(book1);
        System.out.println("\n-------------------------\n");
        System.out.println(book2);
        System.out.println("\n-------------------------\n");
        System.out.println(book3);
    }
}
