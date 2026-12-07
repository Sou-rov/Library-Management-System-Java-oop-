public class Login {
    public boolean login() {
        System.out.print("Enter Username: ");
        String name = Main.sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = Main.sc.nextLine();
        for (int i = 0; i < Main.userCount; i++) {
            if (Main.username[i].equals(name) &&
                Main.password[i].equals(pass)) {
                System.out.println("Login successful!");
                System.out.println("Welcome " + name);
                return true;
            }
        }
        System.out.println("Invalid username or password!");
        return false;
    }
}

