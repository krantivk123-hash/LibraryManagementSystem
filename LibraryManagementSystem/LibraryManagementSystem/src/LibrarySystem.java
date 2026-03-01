import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter Genre: ");
                    String genre = scanner.nextLine();
                    library.addBook(new Book(isbn, title, author, genre));
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    String memberId = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Contact: ");
                    String contact = scanner.nextLine();
                    library.addMember(new Member(memberId, name, contact));
                    System.out.println("Member registered successfully!");
                    break;

                case 3:
                    library.displayAllBooks();
                    break;

                case 4:
                    library.displayAvailableBooks();
                    break;

                case 5:
                    System.out.print("Enter keyword: ");
                    String keyword = scanner.nextLine();
                    ArrayList<Book> results = library.searchBooks(keyword);
                    for (Book book : results) book.displayInfo();
                    break;

                case 6:
                    System.out.print("Enter Member ID: ");
                    memberId = scanner.nextLine();
                    System.out.print("Enter Book ISBN: ");
                    isbn = scanner.nextLine();
                    Member member = library.findMemberById(memberId);
                    Book book = library.findBookByIsbn(isbn);
                    if (member != null && book != null && member.borrowBook(book))
                        System.out.println("Book borrowed successfully!");
                    else
                        System.out.println("Borrow failed!");
                    break;

                case 7:
                    System.out.print("Enter Member ID: ");
                    memberId = scanner.nextLine();
                    System.out.print("Enter Book ISBN: ");
                    isbn = scanner.nextLine();
                    member = library.findMemberById(memberId);
                    book = library.findBookByIsbn(isbn);
                    if (member != null && book != null && member.returnBook(book))
                        System.out.println("Book returned successfully!");
                    else
                        System.out.println("Return failed!");
                    break;

                case 8:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        scanner.close();
    }
}
