public class ReturnBook {
    public void returnBook() {
        System.out.print("Enter Book ID: ");
        String id = Main.sc.nextLine();
        System.out.print("Enter Member ID: ");
        String member = Main.sc.nextLine();
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(id)) {
                if (Main.available[i]) {
                    System.out.println("Book is not borrowed!");
                    return;
                }
                if (!Main.borrowedBy[i].equals(member)) {
                    System.out.println("This book was borrowed by another member!");
                    return;
                }
                Main.available[i] = true;
                Main.borrowedBy[i] = "";
                FileHandling.saveData();
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }
}
