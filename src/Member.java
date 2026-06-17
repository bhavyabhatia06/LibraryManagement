public class Member {
    private int memberId;
    private String name;
    private String email;
    private String phone;
    private int booksIssued;

    public Member(int memberId, String name, String email, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.booksIssued = 0;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public int getBooksIssued() { return booksIssued; }

    public void setBooksIssued(int booksIssued) {
        this.booksIssued = booksIssued;
    }

    public void display() {
        System.out.println("ID: " + memberId + " | Name: " + name +
                " | Email: " + email + " | Phone: " + phone +
                " | Books Issued: " + booksIssued);
    }
}