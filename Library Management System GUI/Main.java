import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static String[] bookId = new String[100];
    static String[] title = new String[100];
    static String[] author = new String[100];
    static boolean[] available = new boolean[100];
    static String[] borrowedBy = new String[100];
    static String[] memberId = new String[100];
    static String[] memberName = new String[100];
    static String[] memberPhone = new String[100];
    static String[] username = new String[100];
    static String[] password = new String[100];
    static String[] userPhone = new String[100];
    static int bookCount = 0;
    static int memberCount = 0;
    static int userCount = 0;
    public static void main(String[] args) {
        FileHandling.loadData();
        Registration registration = new Registration();
        Login login = new Login();
        ForgetPassword forget = new ForgetPassword();
        AddBook addBook = new AddBook();
        ViewAllBooks view = new ViewAllBooks();
        SearchBook search = new SearchBook();
        BorrowBook borrow = new BorrowBook();
        ReturnBook returnBook = new ReturnBook();
        UpdateBook update = new UpdateBook();
        DeleteBook delete = new DeleteBook();
        AddMember addMember = new AddMember();
        ViewMember viewMember = new ViewMember();
        ExitSystem exit = new ExitSystem();
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.println("\n===== Library System =====");
            System.out.println("1. Registration");
            System.out.println("2. Login");
            System.out.println("3. Forget Password");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    registration.register();
                    break;
                case "2":
                    loggedIn = login.login();
                    break;
                case "3":
                    forget.resetPassword();
                    break;
                case "4":
                    exit.exit();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Update Book Information");
            System.out.println("7. Delete Book");
            System.out.println("8. Add New Member");
            System.out.println("9. View Member Information");
            System.out.println("10. Exit System");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    addBook.addBook();
                    break;
                case "2":
                    view.viewBooks();
                    break;
                case "3":
                    search.searchBook();
                    break;
                case "4":
                    borrow.borrowBook();
                    break;
                case "5":
                    returnBook.returnBook();
                    break;
                case "6":
                    update.updateBook();
                    break;
                case "7":
                    delete.deleteBook();
                    break;
                case "8":
                    addMember.addMember();
                    break;
                case "9":
                    viewMember.viewMember();
                    break;
                case "10":
                    exit.exit();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

