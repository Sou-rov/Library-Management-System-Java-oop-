public class ExitSystem {
    public void exit() {
        FileHandling.saveData();
        System.out.println("\nThank you for using");
        System.out.println("Library Management System!");
        System.exit(0);
    }
}
