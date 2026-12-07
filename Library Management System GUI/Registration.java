public class Registration {
    public void register() {
        if (Main.userCount >= 100) {
            System.out.println("User storage is full!");
            return;
        }
        System.out.print("Enter Username: ");
        String name = Main.sc.nextLine();
        if (name.isEmpty()) {
            System.out.println("Username cannot be empty!");
            return;
        }
        for (int i = 0; i < Main.userCount; i++) {
            if (Main.username[i].equals(name)) {
                System.out.println("Username already exists!");
                return;
            }
        }
        System.out.print("Enter Password: ");
        String pass = Main.sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = Main.sc.nextLine();
        if (pass.isEmpty() || phone.isEmpty()) {
            System.out.println("Fields cannot be empty!");
            return;
        }
        Main.username[Main.userCount] = name;
        Main.password[Main.userCount] = pass;
        Main.userPhone[Main.userCount] = phone;
        Main.userCount++;
        FileHandling.saveData();
        System.out.println("Registration successful!");
    }
}

