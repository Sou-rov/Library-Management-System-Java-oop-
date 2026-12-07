public class SearchBook {
    public void searchBook() {
        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by Book Title");
        System.out.print("Enter choice: ");
        String choice = Main.sc.nextLine();
        System.out.print("Enter search value: ");
        String search = Main.sc.nextLine();
        boolean found = false;
        for (int i = 0; i < Main.bookCount; i++) {
            if ((choice.equals("1") &&
                    Main.bookId[i].equalsIgnoreCase(search)) ||
                (choice.equals("2") &&
                    Main.title[i].equalsIgnoreCase(search))) {
                System.out.println("\nBook Found!");
                System.out.println("ID: " + Main.bookId[i]);
                System.out.println("Title: " + Main.title[i]);
                System.out.println("Author: " + Main.author[i]);
                System.out.println("Available: " + Main.available[i]);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found!");
        }
    }
}
