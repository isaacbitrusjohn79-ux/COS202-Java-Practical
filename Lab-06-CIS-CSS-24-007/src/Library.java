
class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Available: " + available);
    }
}

public class Library {
    private Book[] books;

    public Library(Book[] books) {
        this.books = books;
    }

    public void borrow(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book borrowed successfully.");
                } else {
                    System.out.println("Book is already borrowed.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void giveBack(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not borrowed.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void displayBooks() {
        for (Book book : books) {
            System.out.println("------------------");
            book.displayBook();
        }
    }

    public static void main(String[] args) {
        Book[] collection = {
            new Book("Java Programming", "John Smith", "ISBN001"),
            new Book("Cyber Security", "David Brown", "ISBN002"),
            new Book("Database Systems", "Peter James", "ISBN003")
        };

        Library library = new Library(collection);

        System.out.println("INITIAL BOOK COLLECTION");
        library.displayBooks();

        System.out.println("\nBORROWING A BOOK");
        library.borrow("ISBN001");

        System.out.println("\nTRYING TO BORROW THE SAME BOOK AGAIN");
        library.borrow("ISBN001");

        System.out.println("\nRETURNING THE BOOK");
        library.giveBack("ISBN001");

        System.out.println("\nFINAL BOOK COLLECTION");
        library.displayBooks();
    }
}
