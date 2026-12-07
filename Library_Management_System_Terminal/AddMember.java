public class AddMember {
    public void addMember() {
        if (Main.memberCount >= 100) {
            System.out.println("Member storage is full!");
            return;
        }
        System.out.print("Enter Member ID: ");
        String id = Main.sc.nextLine();
        for (int i = 0; i < Main.memberCount; i++) {
            if (Main.memberId[i].equals(id)) {
                System.out.println("Member ID already exists!");
                return;
            }
        }
        System.out.print("Enter Member Name: ");
        String name = Main.sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = Main.sc.nextLine();
        Main.memberId[Main.memberCount] = id;
        Main.memberName[Main.memberCount] = name;
        Main.memberPhone[Main.memberCount] = phone;
        Main.memberCount++;
        FileHandling.saveData();
        System.out.println("Member added successfully!");
    }
}
