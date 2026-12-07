public class DeleteBook {
    public void deleteBook() {
        System.out.print("Enter Book ID: ");
        String id = Main.sc.nextLine();
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(id)) {
                if (!Main.available[i]) {
                    System.out.println("Cannot delete a borrowed book!");
                    return;
                }
                for (int j = i; j < Main.bookCount - 1; j++) {
                    Main.bookId[j] = Main.bookId[j + 1];
                    Main.title[j] = Main.title[j + 1];
                    Main.author[j] = Main.author[j + 1];
                    Main.available[j] = Main.available[j + 1];
                    Main.borrowedBy[j] = Main.borrowedBy[j + 1];
                }
                Main.bookCount--;
                Main.bookId[Main.bookCount] = null;
                Main.title[Main.bookCount] = null;
                Main.author[Main.bookCount] = null;
                Main.borrowedBy[Main.bookCount] = null;
                FileHandling.saveData();
                System.out.println("Book deleted successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

