package library;

public class Member extends Person {
    private String phone;
    private int activeLoans;

    public Member(String id, String name, String phone) {
        super(id, name);
        setPhone(phone);
        this.activeLoans = 0;
    }

    public int getActiveLoans() { return activeLoans; }
    public String getPhone() { return phone; }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) throw new IllegalArgumentException("Phone cannot be empty.");
        this.phone = phone;
    }

    public void addLoan() {
        if (activeLoans >= 5) throw new IllegalStateException("Member reached the loan limit.");
        activeLoans++;
    }

    public void removeLoan() {
        if (activeLoans == 0) throw new IllegalStateException("Member has no active loans.");
        activeLoans--;
    }

    @Override
    public String getRole() { return "Member"; }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | " + phone + " | active loans: " + activeLoans;
    }
}
