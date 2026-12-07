public class UpdateBook {
    public void updateBook() {
        System.out.print("Enter Book ID: ");
        String id = Main.sc.nextLine();
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(id)) {
                if (!Main.available[i]) {
                    System.out.println("Return the book before updating!");
                    return;
                }
                System.out.print("Enter New Title: ");
                Main.title[i] = Main.sc.nextLine();
                System.out.print("Enter New Author: ");
                Main.author[i] = Main.sc.nextLine();
                FileHandling.saveData();
                System.out.println("Book updated successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

