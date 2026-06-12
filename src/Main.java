import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("===== Library Book Management =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Remove Book");
            System.out.println("4. Search Book by ISBN");
            System.out.println("5. Buy Book");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Book Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Number of Copies: ");
                    int count = scanner.nextInt();

                    Book newBook = new Book(title, author, isbn, count);
                    library.addBook(newBook);
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter ISBN of book to remove: ");
                    String removeIsbn = scanner.nextLine();
                    library.removeBook(removeIsbn);
                    break;

                case 4:
                    System.out.print("Enter ISBN to search: ");
                    String searchIsbn = scanner.nextLine();
                    library.searchBook(searchIsbn);
                    break;

                case 5:
                    System.out.print("Enter ISBN to buy: ");
                    String buyIsbn = scanner.nextLine();
                    System.out.print("Enter Books Count you want: ");
                    int bookCount = scanner.nextInt();
                    library.buyBook(buyIsbn, bookCount);
                    break;

                case 6:
                    System.out.println("👋 Exiting program...");
                    scanner.close();
                    return;

                default:
                    System.out.println("⚠️ Invalid choice! Try again.\n");
            }
        }
    }
}
