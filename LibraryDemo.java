public class LibraryDemo {

    // Book class
    static class Book {
        private String title;
        private String author;

        // Constructor
        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        // Getters
        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        // ToString for easy printing
        @Override
        public String toString() {
            return "\"" + title + "\" by " + author;
        }
    }

    // Library class
    static class Library {
        private Book[] books;
        private int count; // number of books currently stored

        // Constructor with max size
        public Library(int size) {
            books = new Book[size];
            count = 0;
        }

        // Add a book if space available
        public void addBook(Book b) {
            if (count < books.length) {
                books[count] = b;
                count++;
                System.out.println("Added: " + b);
            } else {
                System.out.println("Library is full! Cannot add " + b);
            }
        }

        // Print all books
        public void printAllBooks() {
            System.out.println("\nAll books in library:");
            for (int i = 0; i < count; i++) {
                System.out.println(books[i]);
            }
        }

        // Find books by author
        public void findByAuthor(String author) {
            System.out.println("\nBooks by " + author + ":");
            boolean found = false;
            for (int i = 0; i < count; i++) {
                if (books[i].getAuthor().equalsIgnoreCase(author)) {
                    System.out.println(books[i]);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No books found by " + author);
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        // Create a library with capacity 5
        Library lib = new Library(5);

        // Add some books
        lib.addBook(new Book("1984", "George Orwell"));
        lib.addBook(new Book("Animal Farm", "George Orwell"));
        lib.addBook(new Book("The Hobbit", "J.R.R. Tolkien"));
        lib.addBook(new Book("The Fellowship of the Ring", "J.R.R. Tolkien"));
        lib.addBook(new Book("Pride and Prejudice", "Jane Austen"));

        // Try adding one more (should fail)
        lib.addBook(new Book("Extra Book", "Unknown"));

        // Print all books
        lib.printAllBooks();

        // Find books by author
        lib.findByAuthor("George Orwell");
        lib.findByAuthor("J.K. Rowling"); // not found
    }
}
