import javax.swing.SwingUtilities;
public class GuiMain {
    public static void main(String[] args) {
        FileHandling.loadData();
        SwingUtilities.invokeLater(() -> {
            LibraryGUI gui = new LibraryGUI();
            gui.setVisible(true);
        });
    }
}
