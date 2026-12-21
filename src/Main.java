import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        Scanner scanner = new Scanner(System.in);

        library.addBook("Core Java", "Cay S. Horstmann");
        library.addBook("Spring in Action", "Craig Walls");
        library.addBook("Clean Code", "Robert C. Martin");

        boolean running = true;
        while (running) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. View books");
            System.out.println("2. Add book");
            System.out.println("3. Register member");
            System.out.println("4. Issue book");
            System.out.println("5. Return book");
            System.out.println("6. Search books");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt(scanner);
            switch (choice) {
                case 1:
                    library.getAllBooks().forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    System.out.println("Added: " + library.addBook(title, author));
                    break;
                case 3:
                    System.out.print("Member name: ");
                    String name = scanner.nextLine();
                    System.out.println("Registered: " + library.registerMember(name));
                    break;
                case 4:
                    System.out.print("Book ID: ");
                    int bookId = readInt(scanner);
                    System.out.print("Member ID: ");
                    int memberId = readInt(scanner);
                    System.out.println(library.issueBook(bookId, memberId)
                            ? "Book issued successfully."
                            : "Could not issue book. Check IDs and availability.");
                    break;
                case 5:
                    System.out.print("Book ID: ");
                    int returnId = readInt(scanner);
                    System.out.println(library.returnBook(returnId)
                            ? "Book returned successfully."
                            : "Could not return book. Check the book ID.");
                    break;
                case 6:
                    System.out.print("Search by title or author: ");
                    String keyword = scanner.nextLine();
                    library.searchBooks(keyword).forEach(System.out::println);
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using the Library Management System.");
                    break;
                default:
                    System.out.println("Please choose a valid option.");
            }
        }
        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
