public class Book {
    // Fields (State)
    String isbn;
    String title;
    String author;
    double price;        // double is primitive type, the default value is 0.0
    int publicationYear;  // int is primitive type, the default value is 0
    double discountPrice;
    // TODO: Add author, price, and publicationYear

    // Parameterized Constructor
    public Book(String isbn, String title, String author, double price, int publicationYear) {
        // TODO: Initialize all 5 fields
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.publicationYear = publicationYear;
    }

    // Default Constructor
    public Book() {
        // TODO: Complete this constructor to set default values
        this("000-0-0000-0", "Unknown", "Unknown", 0.0, 1990);
    }

    // Methods (Behaviors)
    // Get book details
    public String getDetails() {
        // TODO: Complete this method to return a formatted string.
        return "[" + this.isbn + "] " + this.title + " by " +
                this.author + " (" + this.publicationYear + ") - " + this.price;
    }

    // Update book price (only if positive)
    public void updatePrice(double newPrice) {
        // TODO: Check if newPrice is valid. If valid, update the price.
        if (newPrice > 0.0)
            this.price = newPrice;
    }

    // Compare with another book
    public boolean isSameBook(Book otherBook) {
        // TODO: Complete this method to return true if this book's ISBN matches
        return otherBook.isbn.equals(this.isbn);
    }

    // Use the discount
    public boolean applyDiscount(double discount) {
        if (discount <= 0.00 || discount >= 100.00) {
            return false;
        } else {
            this.price = this.price * ((100-discount) / 100);
            return true;
        }
    }
}