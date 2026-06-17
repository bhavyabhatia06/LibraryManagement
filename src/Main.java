import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Sample data so you can test right away
        library.addBook(1, "The Alchemist", "Paulo Coelho", "Fiction", 3);
        library.addBook(2, "Clean Code", "Robert Martin", "Technology", 2);
        library.addBook(3, "Atomic Habits", "James Clear", "Self-Help", 4);
        library.addMember(1, "Bhavya", "bhavya@email.com", "9876543210");
        library.addMember(2, "Rahul", "rahul@email.com", "9123456789");

        int choice;
        do {
            System.out.println("\n========== LIBRARY MANAGEMENT ==========");
            System.out.println("1. Display All Books");
            System.out.println("2. Add New Book");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Search Book by Author");
            System.out.println("5. Display All Members");
            System.out.println("6. Add New Member");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. View All Transactions");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> library.displayAllBooks();
                case 2 -> {
                    System.out.print("Book ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Title: "); String title = sc.nextLine();
                    System.out.print("Author: "); String author = sc.nextLine();
                    System.out.print("Genre: "); String genre = sc.nextLine();
                    System.out.print("Copies: "); int copies = sc.nextInt();
                    library.addBook(id, title, author, genre, copies);
                }
                case 3 -> { System.out.print("Enter title keyword: "); library.searchByTitle(sc.nextLine()); }
                case 4 -> { System.out.print("Enter author name: "); library.searchByAuthor(sc.nextLine()); }
                case 5 -> library.displayAllMembers();
                case 6 -> {
                    System.out.print("Member ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Phone: "); String phone = sc.nextLine();
                    library.addMember(id, name, email, phone);
                }
                case 7 -> {
                    System.out.print("Book ID: "); int bid = sc.nextInt();
                    System.out.print("Member ID: "); int mid = sc.nextInt();
                    library.issueBook(bid, mid);
                }
                case 8 -> {
                    System.out.print("Transaction ID: "); int tid = sc.nextInt();
                    library.returnBook(tid);
                }
                case 9 -> library.displayAllTransactions();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}