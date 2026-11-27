package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate borrowDate;
    private LocalDate dueDate;
    private boolean returned;

    public Loan(Book book, Member member, int loanDays) {
        if (book == null || member == null || loanDays <= 0) {
            throw new IllegalArgumentException("Invalid loan details.");
        }
        this.book = book;
        this.member = member;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(loanDays);
        this.returned = false;
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returned; }
    public boolean isOverdue() { return !returned && LocalDate.now().isAfter(dueDate); }

    public void renew(int extraDays) {
        if (returned) throw new IllegalStateException("Returned loan cannot be renewed.");
        if (extraDays <= 0) throw new IllegalArgumentException("Extra days must be positive.");
        dueDate = dueDate.plusDays(extraDays);
    }

    public double calculateFine() {
        if (returned) return 0.0;
        long lateDays = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        return lateDays > 0 ? lateDays * 1.0 : 0.0;
    }

    public void close() {
        if (returned) throw new IllegalStateException("Loan is already closed.");
        returned = true;
    }

    @Override
    public String toString() {
        return book.getIsbn() + " | " + book.getTitle() + " -> " + member.getName()
                + " | Due: " + dueDate + " | Fine: $" + String.format("%.2f", calculateFine())
                + " | " + (returned ? "Returned" : "Active");
    }
}
