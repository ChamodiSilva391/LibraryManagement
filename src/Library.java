import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!\n");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.\n");
            return;
        }

        System.out.println("\n📚 Book List:");
        for (Book book: books) {
            book.displayInfo();
        }
        System.out.println();
    }

    public void removeBook(String isbn) {
        boolean found = false;
        for (Book book: books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                books.remove(book);
                System.out.println("🗑️ Book removed successfully!\n");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ No book found with ISBN: " + isbn + "\n");
        }
    }


    public void searchBook(String isbn) {
        boolean found = false;
        for (Book book: books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                System.out.println("\n📖 Book Found:");
                book.displayInfo();
                System.out.println();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ No book found with ISBN: " + isbn + "\n");
        }
    }

    // 🛒 Buy Book (reduce count)
    public void buyBook(String isbn, int bookCount) {
        boolean found = false;
        for (Book book: books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                found = true;
                if (book.getCount() > 0) {
                    book.reduceCount(bookCount);
                    System.out.println("✅ You bought " + bookCount +" copy of \"" + book.getTitle() + "\"");
                    System.out.println("📦 Remaining stock: " + book.getCount() + "\n");
                } else {
                    System.out.println("❌ Sold Out! No copies left for \"" + book.getTitle() + "\".\n");
                }
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ No book found with ISBN: " + isbn + "\n");
        }
    }
}
