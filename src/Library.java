package library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final String name;
    private final List<Book> books;
    private final List<Member> members;
    private final List<Loan> loans;
    private final Map<String, List<Member>> reservations;

    public Library(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Library name cannot be empty.");
        this.name = name;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
        this.reservations = new HashMap<>();
    }

    public String getName() { return name; }

    public void addBook(Book book) {
        if (findBookByIsbn(book.getIsbn()) != null) throw new IllegalArgumentException("ISBN already exists.");
        books.add(book);
    }

    public void registerMember(Member member) {
        if (findMember(member.getId()) != null) throw new IllegalArgumentException("Member ID already exists.");
        members.add(member);
    }

    public Book findBook(String query) {
        if (query == null) return null;
        String normalized = query.toLowerCase();
        return books.stream().filter(b -> b.getIsbn().equalsIgnoreCase(query)
                || b.getTitle().toLowerCase().contains(normalized)).findFirst().orElse(null);
    }

    private Book findBookByIsbn(String isbn) {
        return books.stream().filter(b -> b.getIsbn().equalsIgnoreCase(isbn)).findFirst().orElse(null);
    }

    public Member findMember(String id) {
        return members.stream().filter(m -> m.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public void updateBook(String isbn, String title, String author) {
        Book book = requireBook(isbn);
        book.setTitle(title);
        book.setAuthor(author);
    }

    public void removeBook(String isbn) {
        Book book = requireBook(isbn);
        if (!book.isAvailable()) throw new IllegalStateException("Borrowed book cannot be removed.");
        if (reservations.containsKey(isbn) && !reservations.get(isbn).isEmpty()) {
            throw new IllegalStateException("Book has active reservations.");
        }
        books.remove(book);
    }

    public void updateMember(String id, String name, String phone) {
        Member member = requireMember(id);
        member.setName(name);
        member.setPhone(phone);
    }

    public void removeMember(String id) {
        Member member = requireMember(id);
        if (member.getActiveLoans() > 0) throw new IllegalStateException("Member has active loans.");
        boolean reserved = reservations.values().stream().anyMatch(queue -> queue.contains(member));
        if (reserved) throw new IllegalStateException("Member has active reservations.");
        members.remove(member);
    }

    public Loan borrowBook(String isbn, String memberId) {
        Book book = requireBook(isbn);
        Member member = requireMember(memberId);
        List<Member> queue = reservations.get(isbn);
        if (!book.isAvailable()) throw new IllegalStateException("Book is already borrowed. Reserve it instead.");
        if (queue != null && !queue.isEmpty() && queue.get(0) != member) {
            throw new IllegalStateException("Book is reserved for another member.");
        }
        book.borrow();
        member.addLoan();
        if (queue != null && !queue.isEmpty()) queue.remove(0);
        Loan loan = new Loan(book, member, 14);
        loans.add(loan);
        return loan;
    }

    public void reserveBook(String isbn, String memberId) {
        Book book = requireBook(isbn);
        Member member = requireMember(memberId);
        if (book.isAvailable()) throw new IllegalStateException("Book is available. Borrow it instead.");
        List<Member> queue = reservations.computeIfAbsent(book.getIsbn(), key -> new ArrayList<>());
        if (queue.contains(member)) throw new IllegalStateException("Member already reserved this book.");
        queue.add(member);
    }

    public void returnBook(String isbn) {
        Loan loan = loans.stream().filter(l -> !l.isReturned()
                && l.getBook().getIsbn().equalsIgnoreCase(isbn)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Active loan not found."));
        loan.close();
        loan.getBook().returnBook();
        loan.getMember().removeLoan();
    }

    public void renewLoan(String isbn) {
        loans.stream().filter(l -> !l.isReturned() && l.getBook().getIsbn().equalsIgnoreCase(isbn))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Active loan not found."))
                .renew(7);
    }

    public Loan findActiveLoan(String isbn) {
        return loans.stream().filter(l -> !l.isReturned() && l.getBook().getIsbn().equalsIgnoreCase(isbn))
                .findFirst().orElse(null);
    }

    private Book requireBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null) throw new IllegalArgumentException("Book not found.");
        return book;
    }

    private Member requireMember(String id) {
        Member member = findMember(id);
        if (member == null) throw new IllegalArgumentException("Member not found.");
        return member;
    }

    public void printAvailableBooks() { books.stream().filter(Book::isAvailable).forEach(System.out::println); }
    public void printBorrowedBooks() { loans.stream().filter(l -> !l.isReturned()).forEach(System.out::println); }
    public void printOverdueBooks() { loans.stream().filter(Loan::isOverdue).forEach(System.out::println); }
    public void printMembers() { members.forEach(System.out::println); }

    public void printReservations() {
        reservations.forEach((isbn, queue) -> {
            if (!queue.isEmpty()) {
                System.out.println(isbn + " -> " + queue.stream().map(Member::getName).toList());
            }
        });
    }
}
