import java.time.LocalDate;

public class Transaction {
    private int transactionId;
    private int bookId;
    private int memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;

    public Transaction(int transactionId, int bookId, int memberId) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(14);
        this.returned = false;
        this.returnDate = null;
    }

    public int getTransactionId() { return transactionId; }
    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isReturned() { return returned; }

    public void returnBook() {
        this.returned = true;
        this.returnDate = LocalDate.now();
    }

    public double calculateFine() {
        if (!returned) {
            long daysLate = LocalDate.now().toEpochDay() - dueDate.toEpochDay();
            if (daysLate > 0) return daysLate * 2.0;
        }
        return 0.0;
    }

    public void display() {
        System.out.println("TxID: " + transactionId + " | BookID: " + bookId +
                " | MemberID: " + memberId + " | Issued: " + issueDate +
                " | Due: " + dueDate +
                " | Returned: " + (returned ? returnDate.toString() : "Not yet") +
                " | Fine: Rs." + calculateFine());
    }
}