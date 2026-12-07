public class ForgetPassword {
    public void resetPassword() {
        System.out.print("Enter Username: ");
        String name = Main.sc.nextLine();
        System.out.print("Enter Registered Phone: ");
        String phone = Main.sc.nextLine();
        for (int i = 0; i < Main.userCount; i++) {
            if (Main.username[i].equals(name) &&
                Main.userPhone[i].equals(phone)) {
                System.out.print("Enter New Password: ");
                String newPass = Main.sc.nextLine();
                if (newPass.isEmpty()) {
                    System.out.println("Password cannot be empty!");
                    return;
                }
                Main.password[i] = newPass;
                FileHandling.saveData();
                System.out.println("Password changed successfully!");
                return;
            }
        }
        System.out.println("Incorrect username or phone number!");
    }
}
