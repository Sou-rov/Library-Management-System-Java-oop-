public class AddBook {
    public void addBook() {
        if (Main.bookCount >= 100) {
            System.out.println("Book storage is full!");
            return;
        }
        System.out.print("Enter Book ID: ");
        String id = Main.sc.nextLine();
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(id)) {
                System.out.println("Book ID already exists!");
                return;
            }
        }
        System.out.print("Enter Book Title: ");
        String title = Main.sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = Main.sc.nextLine();
        Main.bookId[Main.bookCount] = id;
        Main.title[Main.bookCount] = title;
        Main.author[Main.bookCount] = author;
        Main.available[Main.bookCount] = true;
        Main.borrowedBy[Main.bookCount] = "";
        Main.bookCount++;
        FileHandling.saveData();
        System.out.println("Book added successfully!");
    }
}

