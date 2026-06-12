public class Book {
    private final String title;
    private final String author;
    private final String isbn; // unique ID for book
    private int count;

    public Book(String title, String author, String isbn, int count) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.count = count;
    }


    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }


    public int getCount() {
        return count;
    }

    public void reduceCount(int bookCount) {
        if (count > 0) {
            count = count - bookCount;
        }
    }


    public void displayInfo() {
        System.out.println("ISBN: " + isbn + " | Title: " + title + " | Author: " + author + " | Available: " + count);
    }
}

