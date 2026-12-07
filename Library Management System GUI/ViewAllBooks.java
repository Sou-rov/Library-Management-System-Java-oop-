public class ViewAllBooks {
    public void viewBooks() {
        if (Main.bookCount == 0) {
            System.out.println("No books available!");
            return;
        }
        System.out.println("\n===== All Books =====");
        for (int i = 0; i < Main.bookCount; i++) {
            System.out.println("Book ID: " + Main.bookId[i]);
            System.out.println("Title: " + Main.title[i]);
            System.out.println("Author: " + Main.author[i]);
            if (Main.available[i]) {
                System.out.println("Status: Available");
            } else {
                System.out.println("Status: Borrowed");
            }
            System.out.println("----------------------");
        }
    }
}

