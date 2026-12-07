public class ViewMember {
    public void viewMember() {
        if (Main.memberCount == 0) {
            System.out.println("No members available!");
            return;
        }
        System.out.println("\n===== Member Information =====");
        for (int i = 0; i < Main.memberCount; i++) {
            System.out.println("Member ID: " + Main.memberId[i]);
            System.out.println("Name: " + Main.memberName[i]);
            System.out.println("Phone: " + Main.memberPhone[i]);
            System.out.println("----------------------");
        }
    }
}

