package library;

import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library("Taif University Library");
        loadSampleData(library);
        runMainMenu(library);
    }

    private static void loadSampleData(Library library) {
        library.addBook(new Book("978-1", "Object-Oriented Programming", "Robert Martin"));
        library.addBook(new Book("978-2", "Clean Code", "Robert Martin"));
        library.addBook(new Book("978-3", "Java Fundamentals", "Herbert Schildt"));
        library.registerMember(new Member("M001","Sarah Ghaleb", "44601478"));
        library.registerMember(new Member("M002","Emas Mutlaq", "44600667"));
        library.registerMember(new Member("M003","Nouf Suleiman", "44601096"));
    }

    private static void runMainMenu(Library library) {
        boolean running = true;
        while (running) {
            printMainMenu(library.getName());
            String choice = INPUT.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> runBookCatalogMenu(library);
                    case "2" -> runBorrowingMenu(library);
                    case "3" -> runMemberMenu(library);
                    case "4" -> runRecordManagementMenu(library);
                    case "5" -> runReservationMenu(library);
                    case "6" -> runReportsMenu(library);
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Operation failed: " + error.getMessage());
                pause();
            }
        }
        System.out.println("Goodbye.");
    }

    private static void printMainMenu(String name) {
        System.out.println("\n========================================");
        System.out.println("       " + name.toUpperCase());
        System.out.println("========================================");
        System.out.println("1. Book Catalog");
        System.out.println("2. Borrowing Services");
        System.out.println("3. Member Management");
        System.out.println("4. Record Management");
        System.out.println("5. Book Reservations");
        System.out.println("6. Library Reports");
        System.out.println("0. Exit");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    private static void runBookCatalogMenu(Library library) {
        boolean back = false;
        while (!back) {
            printSubMenu("BOOK CATALOG", new String[]{
                    "Add a book", "Search for a book", "Check book availability", "Display available books"});
            String choice = INPUT.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addBook(library);
                    case "2" -> searchBook(library);
                    case "3" -> checkAvailability(library);
                    case "4" -> library.printAvailableBooks();
                    case "0" -> back = true;
                    default -> System.out.println("Invalid choice.");
                }
                if (!back) pause();
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Operation failed: " + error.getMessage());
                pause();
            }
        }
    }

    private static void runBorrowingMenu(Library library) {
        boolean back = false;
        while (!back) {
            printSubMenu("BORROWING SERVICES", new String[]{
                    "Borrow a book", "Return a book", "Renew a loan", "Calculate late fine"});
            String choice = INPUT.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> borrowBook(library);
                    case "2" -> returnBook(library);
                    case "3" -> renewLoan(library);
                    case "4" -> calculateFine(library);
                    case "0" -> back = true;
                    default -> System.out.println("Invalid choice.");
                }
                if (!back) pause();
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Operation failed: " + error.getMessage());
                pause();
            }
        }
    }

    private static void runMemberMenu(Library library) {
        boolean back = false;
        while (!back) {
            printSubMenu("MEMBER MANAGEMENT", new String[]{
                    "Register a member", "Display registered members"});
            String choice = INPUT.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> registerMember(library);
                    case "2" -> library.printMembers();
                    case "0" -> back = true;
                    default -> System.out.println("Invalid choice.");
                }
                if (!back) pause();
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Operation failed: " + error.getMessage());
                pause();
            }
        }
    }

    private static void runRecordManagementMenu(Library library) {
        boolean back = false;
        while (!back) {
            printSubMenu("RECORD MANAGEMENT", new String[]{
                    "Update book data", "Remove a damaged book", "Update member data", "Remove a member"});
            String choice = INPUT.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> updateBook(library);
                    case "2" -> removeBook(library);
                    case "3" -> updateMember(library);
                    case "4" -> removeMember(library);
                    case "0" -> back = true;
                    default -> System.out.println("Invalid choice.");
                }
                if (!back) pause();
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Operation failed: " + error.getMessage());
                pause();
            }
        }
    }

    private static void runReservationMenu(Library library) {
        boolean back = false;
        while (!back) {
            printSubMenu("BOOK RESERVATIONS", new String[]{
                    "Reserve a borrowed book", "Display reservation queue"});
            String choice = INPUT.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> reserveBook(library);
                    case "2" -> library.printReservations();
                    case "0" -> back = true;
                    default -> System.out.println("Invalid choice.");
                }
                if (!back) pause();
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Operation failed: " + error.getMessage());
                pause();
            }
        }
    }

    private static void runReportsMenu(Library library) {
        boolean back = false;
        while (!back) {
            printSubMenu("LIBRARY REPORTS", new String[]{
                    "Display available books", "Display borrowed books", "Display overdue books",
                    "Display registered members", "Display reservation queue"});
            String choice = INPUT.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> library.printAvailableBooks();
                    case "2" -> library.printBorrowedBooks();
                    case "3" -> library.printOverdueBooks();
                    case "4" -> library.printMembers();
                    case "5" -> library.printReservations();
                    case "0" -> back = true;
                    default -> System.out.println("Invalid choice.");
                }
                if (!back) pause();
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Operation failed: " + error.getMessage());
                pause();
            }
        }
    }

    private static void printSubMenu(String title, String[] options) {
        System.out.println("\n----------------------------------------");
        System.out.println("         " + title);
        System.out.println("----------------------------------------");
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.println("0. Back to main menu");
        System.out.print("Enter your choice: ");
    }

    private static void addBook(Library library) {
        System.out.print("ISBN: "); String isbn = INPUT.nextLine();
        System.out.print("Title: "); String title = INPUT.nextLine();
        System.out.print("Author: "); String author = INPUT.nextLine();
        library.addBook(new Book(isbn, title, author));
        System.out.println("Book added successfully.");
    }

    private static void searchBook(Library library) {
        System.out.print("ISBN or title keyword: ");
        Book book = library.findBook(INPUT.nextLine());
        System.out.println(book == null ? "Book not found." : book);
    }

    private static void registerMember(Library library) {
        System.out.print("Member ID: "); String id = INPUT.nextLine();
        System.out.print("Name: "); String name = INPUT.nextLine();
        System.out.print("Phone: "); String phone = INPUT.nextLine();
        library.registerMember(new Member(id, name, phone));
        System.out.println("Member registered successfully.");
    }

    private static void borrowBook(Library library) {
        System.out.print("ISBN: "); String isbn = INPUT.nextLine();
        System.out.print("Member ID: "); String memberId = INPUT.nextLine();
        System.out.println(library.borrowBook(isbn, memberId));
    }

    private static void returnBook(Library library) {
        System.out.print("ISBN: ");
        library.returnBook(INPUT.nextLine());
        System.out.println("Book returned successfully.");
    }

    private static void renewLoan(Library library) {
        System.out.print("ISBN: ");
        library.renewLoan(INPUT.nextLine());
        System.out.println("Loan renewed successfully.");
    }

    private static void reserveBook(Library library) {
        System.out.print("ISBN: "); String isbn = INPUT.nextLine();
        System.out.print("Member ID: "); String memberId = INPUT.nextLine();
        library.reserveBook(isbn, memberId);
        System.out.println("Reservation added successfully.");
    }

    private static void updateBook(Library library) {
        System.out.print("ISBN: "); String isbn = INPUT.nextLine();
        System.out.print("New title: "); String title = INPUT.nextLine();
        System.out.print("New author: "); String author = INPUT.nextLine();
        library.updateBook(isbn, title, author);
        System.out.println("Book updated successfully.");
    }

    private static void removeBook(Library library) {
        System.out.print("ISBN of damaged book: ");
        library.removeBook(INPUT.nextLine());
        System.out.println("Book removed successfully.");
    }

    private static void updateMember(Library library) {
        System.out.print("Member ID: "); String id = INPUT.nextLine();
        System.out.print("New name: "); String name = INPUT.nextLine();
        System.out.print("New phone: "); String phone = INPUT.nextLine();
        library.updateMember(id, name, phone);
        System.out.println("Member updated successfully.");
    }

    private static void removeMember(Library library) {
        System.out.print("Member ID: ");
        library.removeMember(INPUT.nextLine());
        System.out.println("Member removed successfully.");
    }

    private static void checkAvailability(Library library) {
        System.out.print("ISBN or title: ");
        Book book = library.findBook(INPUT.nextLine());
        System.out.println(book == null ? "Book not found." : (book.isAvailable() ? "Available." : "Borrowed."));
    }

    private static void calculateFine(Library library) {
        System.out.print("ISBN: ");
        Loan loan = library.findActiveLoan(INPUT.nextLine());
        System.out.printf("Fine: $%.2f%n", loan == null ? 0.0 : loan.calculateFine());
    }

    private static void pause() {
        System.out.println("Press Enter to return to the previous menu...");
        INPUT.nextLine();
    }
}
