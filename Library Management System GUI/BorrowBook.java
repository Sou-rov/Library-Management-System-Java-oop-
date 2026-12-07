public class BorrowBook {
    public void borrowBook() {
        System.out.print("Enter Book ID: ");
        String id = Main.sc.nextLine();
        System.out.print("Enter Member ID: ");
        String member = Main.sc.nextLine();
        boolean memberFound = false;
        for (int i = 0; i < Main.memberCount; i++) {
            if (Main.memberId[i].equals(member)) {
                memberFound = true;
                break;
            }
        }
        if (!memberFound) {
            System.out.println("Member not found!");
            return;
        }
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(id)) {
                if (!Main.available[i]) {
                    System.out.println("Book already borrowed!");
                    return;
                }
                Main.available[i] = false;
                Main.borrowedBy[i] = member;
                FileHandling.saveData();
                System.out.println("Book borrowed successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }
}
