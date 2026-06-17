import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private int transactionCounter = 1;

    // ── BOOK METHODS ──────────────────────────────────────────
    public void addBook(int id, String title, String author, String genre, int copies) {
        books.add(new Book(id, title, author, genre, copies));
        System.out.println("Book added successfully!");
    }

    public void displayAllBooks() {
        if (books.isEmpty()) { System.out.println("No books available."); return; }
        System.out.println("\n--- All Books ---");
        for (Book b : books) b.display();
    }

    public void searchByTitle(String keyword) {
        System.out.println("\n--- Search Results ---");
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                b.display(); found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }

    public void searchByAuthor(String keyword) {
        System.out.println("\n--- Search Results ---");
        boolean found = false;
        for (Book b : books) {
            if (b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                b.display(); found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }

    // ── MEMBER METHODS ────────────────────────────────────────
    public void addMember(int id, String name, String email, String phone) {
        members.add(new Member(id, name, email, phone));
        System.out.println("Member registered successfully!");
    }

    public void displayAllMembers() {
        if (members.isEmpty()) { System.out.println("No members registered."); return; }
        System.out.println("\n--- All Members ---");
        for (Member m : members) m.display();
    }

    // ── ISSUE & RETURN ────────────────────────────────────────
    public void issueBook(int bookId, int memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null) { System.out.println("Book not found."); return; }
        if (member == null) { System.out.println("Member not found."); return; }
        if (book.getAvailableCopies() == 0) { System.out.println("No copies available."); return; }
        if (member.getBooksIssued() >= 3) { System.out.println("Member already has 3 books."); return; }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        member.setBooksIssued(member.getBooksIssued() + 1);
        transactions.add(new Transaction(transactionCounter++, bookId, memberId));
        System.out.println("Book issued successfully! Due in 14 days.");
    }

    public void returnBook(int transactionId) {
        for (Transaction t : transactions) {
            if (t.getTransactionId() == transactionId && !t.isReturned()) {
                t.returnBook();
                findBook(t.getBookId()).setAvailableCopies(findBook(t.getBookId()).getAvailableCopies() + 1);
                findMember(t.getMemberId()).setBooksIssued(findMember(t.getMemberId()).getBooksIssued() - 1);
                double fine = t.calculateFine();
                System.out.println("Book returned successfully!");
                if (fine > 0) System.out.println("Fine to pay: Rs." + fine);
                else System.out.println("No fine. Returned on time!");
                return;
            }
        }
        System.out.println("Transaction not found or already returned.");
    }

    public void displayAllTransactions() {
        if (transactions.isEmpty()) { System.out.println("No transactions yet."); return; }
        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) t.display();
    }

    // ── HELPERS ───────────────────────────────────────────────
    private Book findBook(int id) {
        for (Book b : books) if (b.getBookId() == id) return b;
        return null;
    }

    private Member findMember(int id) {
        for (Member m : members) if (m.getMemberId() == id) return m;
        return null;
    }
}