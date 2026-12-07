import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class LibraryGUI extends JFrame {
    private final Color navy = new Color(25, 45, 75);
    private final Color blue = new Color(45, 105, 170);
    private final Color light = new Color(244, 247, 251);

    private JPanel content;

    public LibraryGUI() {
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 680);
        setMinimumSize(new Dimension(850, 580));
        setLocationRelativeTo(null);
        showLogin();
    }

    private void styleButton(JButton b) {
        b.setFocusPainted(false);
        b.setBackground(blue);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setBorder(new EmptyBorder(11, 16, 11, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private JTextField field(int columns) {
        JTextField f = new JTextField(columns);
        f.setFont(new Font("SansSerif", Font.PLAIN, 14));
        return f;
    }

    private void showLogin() {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(light);

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(32, 42, 32, 42));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(navy);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Sign in to continue");
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField username = field(22);
        JPasswordField password = new JPasswordField(22);

        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(28));

        card.add(new JLabel("Username"));
        card.add(Box.createVerticalStrut(5));
        card.add(username);
        card.add(Box.createVerticalStrut(15));

        card.add(new JLabel("Password"));
        card.add(Box.createVerticalStrut(5));
        card.add(password);
        card.add(Box.createVerticalStrut(22));

        JButton login = new JButton("Login");
        styleButton(login);
        login.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton register = new JButton("Create account");
        JButton forgot = new JButton("Forgot password?");

        register.setAlignmentX(Component.CENTER_ALIGNMENT);
        forgot.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(login);
        card.add(Box.createVerticalStrut(10));
        card.add(register);
        card.add(forgot);

        outer.add(card);
        setContentPane(outer);

        login.addActionListener(e -> {
            String u = username.getText().trim();
            String pw = new String(password.getPassword());

            for (int i = 0; i < Main.userCount; i++) {
                if (Main.username[i].equals(u)
                        && Main.password[i].equals(pw)) {
                    showDashboard(u);
                    return;
                }
            }

            message("Invalid username or password!",
                    JOptionPane.ERROR_MESSAGE);
        });

        register.addActionListener(e -> registerDialog());
        forgot.addActionListener(e -> forgotDialog());

        getRootPane().setDefaultButton(login);
        revalidate();
        repaint();
    }

    private void registerDialog() {
        JTextField u = field(18);
        JTextField phone = field(18);
        JPasswordField pw = new JPasswordField(18);

        Object[] form = {
            "Username:", u,
            "Password:", pw,
            "Phone number:", phone
        };

        int result = JOptionPane.showConfirmDialog(
                this, form, "Registration",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        String name = u.getText().trim();
        String pass = new String(pw.getPassword());
        String ph = phone.getText().trim();

        if (name.isEmpty() || pass.isEmpty() || ph.isEmpty()) {
            message("All fields are required.", 2);
            return;
        }

        if (Main.userCount >= 100) {
            message("User storage is full.", 2);
            return;
        }

        for (int i = 0; i < Main.userCount; i++) {
            if (Main.username[i].equals(name)) {
                message("Username already exists.", 2);
                return;
            }
        }

        Main.username[Main.userCount] = name;
        Main.password[Main.userCount] = pass;
        Main.userPhone[Main.userCount] = ph;
        Main.userCount++;

        FileHandling.saveData();
        message("Registration successful.", 1);
    }

    private void forgotDialog() {
        JTextField u = field(18);
        JTextField ph = field(18);
        JPasswordField pw = new JPasswordField(18);

        Object[] form = {
            "Username:", u,
            "Registered phone:", ph,
            "New password:", pw
        };

        int result = JOptionPane.showConfirmDialog(
                this, form, "Reset Password",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        String name = u.getText().trim();
        String phone = ph.getText().trim();
        String pass = new String(pw.getPassword());

        if (pass.isEmpty()) {
            message("Password cannot be empty.", 2);
            return;
        }

        for (int i = 0; i < Main.userCount; i++) {
            if (Main.username[i].equals(name)
                    && Main.userPhone[i].equals(phone)) {

                Main.password[i] = pass;
                FileHandling.saveData();

                message("Password changed successfully.", 1);
                return;
            }
        }

        message("Incorrect username or phone number.", 2);
    }

    private void showDashboard(String user) {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(light);

        JPanel sidebar = new JPanel();
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(new EmptyBorder(24, 14, 20, 14));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel brand = new JLabel(
                "<html><b>LIBRARY<br>MANAGEMENT</b></html>"
        );

        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 20));
        brand.setBorder(new EmptyBorder(0, 8, 30, 0));
        sidebar.add(brand);

        String[][] nav = {
            {"Dashboard", "dashboard"},
            {"Books", "books"},
            {"Members", "members"}
        };

        for (String[] item : nav) {
            JButton b = new JButton(item[0]);

            b.setMaximumSize(new Dimension(190, 42));
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setForeground(Color.WHITE);
            b.setBackground(navy);
            b.setBorder(new EmptyBorder(10, 12, 10, 8));
            b.setFocusPainted(false);

            b.addActionListener(e -> {
                if (item[1].equals("dashboard")) {
                    dashboardPanel(user);
                } else if (item[1].equals("books")) {
                    booksPanel();
                } else {
                    membersPanel();
                }
            });

            sidebar.add(b);
            sidebar.add(Box.createVerticalStrut(7));
        }

        sidebar.add(Box.createVerticalGlue());

        JButton logout = new JButton("Logout");
        styleButton(logout);
        logout.setMaximumSize(new Dimension(190, 42));
        logout.addActionListener(e -> showLogin());

        sidebar.add(logout);

        content = new JPanel(new BorderLayout());
        content.setBackground(light);

        root.add(sidebar, BorderLayout.WEST);
        root.add(content, BorderLayout.CENTER);

        setContentPane(root);
        dashboardPanel(user);

        revalidate();
        repaint();
    }

    private void heading(String title, String subtitle) {
        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel h = new JLabel(title);
        h.setFont(new Font("SansSerif", Font.BOLD, 26));
        h.setForeground(navy);

        JLabel s = new JLabel(subtitle);
        s.setForeground(Color.GRAY);

        top.add(h);
        top.add(Box.createVerticalStrut(5));
        top.add(s);

        top.setBorder(new EmptyBorder(28, 30, 20, 30));
        content.add(top, BorderLayout.NORTH);
    }

    private JPanel pageBody() {
        JPanel body = new JPanel(new BorderLayout(15, 15));
        body.setOpaque(false);
        body.setBorder(new EmptyBorder(0, 30, 28, 30));

        content.add(body, BorderLayout.CENTER);
        return body;
    }

    private void dashboardPanel(String user) {
        content.removeAll();

        heading("Dashboard",
                "Welcome, " + user + ". Manage your library from here.");

        JPanel body = pageBody();

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setOpaque(false);

        statCard(cards, "Total Books",
                String.valueOf(Main.bookCount));

        statCard(cards, "Total Members",
                String.valueOf(Main.memberCount));

        int borrowed = 0;

        for (int i = 0; i < Main.bookCount; i++) {
            if (!Main.available[i]) borrowed++;
        }

        statCard(cards, "Borrowed Books",
                String.valueOf(borrowed));

        body.add(cards, BorderLayout.NORTH);

        JPanel actions = new JPanel(new GridLayout(2, 3, 14, 14));
        actions.setOpaque(false);

        String[] names = {
            "Add New Book",
            "View All Books",
            "Search Book",
            "Borrow Book",
            "Return Book",
            "Add New Member"
        };

        for (String n : names) {
            JButton b = new JButton(n);
            styleButton(b);

            b.addActionListener(e -> {
                switch (n) {
                    case "Add New Book":
                        addBookDialog();
                        break;
                    case "View All Books":
                        booksPanel();
                        break;
                    case "Search Book":
                        searchDialog();
                        break;
                    case "Borrow Book":
                        borrowDialog();
                        break;
                    case "Return Book":
                        returnDialog();
                        break;
                    default:
                        addMemberDialog();
                }
            });

            actions.add(b);
        }

        body.add(actions, BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }

    private JLabel statCard(JPanel parent,
                            String name, String value) {

        JPanel c = new JPanel();
        c.setBackground(Color.WHITE);

        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 238)),
                new EmptyBorder(18, 18, 18, 18)
        ));

        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));

        JLabel v = new JLabel(value);
        v.setFont(new Font("SansSerif", Font.BOLD, 30));
        v.setForeground(blue);

        JLabel l = new JLabel(name);
        l.setForeground(Color.DARK_GRAY);

        c.add(v);
        c.add(Box.createVerticalStrut(8));
        c.add(l);

        parent.add(c);
        return v;
    }

    private void booksPanel() {
        content.removeAll();
        heading("Books", "View and manage all books.");

        JPanel body = pageBody();

        String[] cols = {
            "Book ID", "Title", "Author",
            "Status", "Borrowed By"
        };

        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (int i = 0; i < Main.bookCount; i++) {
            model.addRow(new Object[]{
                Main.bookId[i],
                Main.title[i],
                Main.author[i],
                Main.available[i] ? "Available" : "Borrowed",
                Main.borrowedBy[i]
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(26);
        table.setFont(new Font("SansSerif", 0, 13));

        body.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.setOpaque(false);

        addActionButton(buttons, "Add Book", this::addBookDialog);
        addActionButton(buttons, "Search", this::searchDialog);
        addActionButton(buttons, "Update",
                () -> updateBookDialog(table));
        addActionButton(buttons, "Delete",
                () -> deleteBookDialog(table));

        body.add(buttons, BorderLayout.SOUTH);

        content.revalidate();
        content.repaint();
    }

    private void membersPanel() {
        content.removeAll();
        heading("Members", "View library members.");

        JPanel body = pageBody();

        String[] cols = {"Member ID", "Name", "Phone"};

        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (int i = 0; i < Main.memberCount; i++) {
            model.addRow(new Object[]{
                Main.memberId[i],
                Main.memberName[i],
                Main.memberPhone[i]
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(26);

        body.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.setOpaque(false);

        addActionButton(buttons, "Add Member", this::addMemberDialog);

        body.add(buttons, BorderLayout.SOUTH);

        content.revalidate();
        content.repaint();
    }

    private void addActionButton(JPanel p,
                                 String name, Runnable action) {
        JButton b = new JButton(name);
        styleButton(b);
        b.addActionListener(e -> action.run());
        p.add(b);
    }

    private void message(String msg, int type) {
        JOptionPane.showMessageDialog(
                this, msg, "Library Management System", type);
    }

    private String ask(String label) {
        String s = JOptionPane.showInputDialog(this, label);
        return s == null ? null : s.trim();
    }

    private void addBookDialog() {
        JTextField id = field(18);
        JTextField title = field(18);
        JTextField author = field(18);

        Object[] form = {
            "Book ID:", id,
            "Book title:", title,
            "Author:", author
        };

        if (JOptionPane.showConfirmDialog(
                this, form, "Add New Book",
                JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;

        String a = id.getText().trim();
        String t = title.getText().trim();
        String w = author.getText().trim();

        if (a.isEmpty() || t.isEmpty() || w.isEmpty()) {
            message("All fields are required.", 2);
            return;
        }

        if (Main.bookCount >= 100) {
            message("Book storage is full.", 2);
            return;
        }

        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(a)) {
                message("Book ID already exists.", 2);
                return;
            }
        }

        int i = Main.bookCount++;

        Main.bookId[i] = a;
        Main.title[i] = t;
        Main.author[i] = w;
        Main.available[i] = true;
        Main.borrowedBy[i] = "";

        FileHandling.saveData();

        message("Book added successfully.", 1);
        booksPanel();
    }

    private void addMemberDialog() {
        JTextField id = field(18);
        JTextField name = field(18);
        JTextField phone = field(18);

        Object[] form = {
            "Member ID:", id,
            "Member name:", name,
            "Phone:", phone
        };

        if (JOptionPane.showConfirmDialog(
                this, form, "Add New Member",
                JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;

        String a = id.getText().trim();
        String n = name.getText().trim();
        String ph = phone.getText().trim();

        if (a.isEmpty() || n.isEmpty() || ph.isEmpty()) {
            message("All fields are required.", 2);
            return;
        }

        if (Main.memberCount >= 100) {
            message("Member storage is full.", 2);
            return;
        }

        for (int i = 0; i < Main.memberCount; i++) {
            if (Main.memberId[i].equals(a)) {
                message("Member ID already exists.", 2);
                return;
            }
        }

        int i = Main.memberCount++;

        Main.memberId[i] = a;
        Main.memberName[i] = n;
        Main.memberPhone[i] = ph;

        FileHandling.saveData();

        message("Member added successfully.", 1);
        membersPanel();
    }

    private void searchDialog() {
        String[] options = {"Book ID", "Book Title"};

        int choice = JOptionPane.showOptionDialog(
                this, "Search by:", "Search Book",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, options, options[0]);

        if (choice < 0) return;

        String value = ask("Enter " + options[choice] + ":");
        if (value == null) return;

        for (int i = 0; i < Main.bookCount; i++) {
            if ((choice == 0
                    && Main.bookId[i].equalsIgnoreCase(value))
                    || (choice == 1
                    && Main.title[i].equalsIgnoreCase(value))) {

                message(
                    "Book found\n"
                    + "ID: " + Main.bookId[i] + "\n"
                    + "Title: " + Main.title[i] + "\n"
                    + "Author: " + Main.author[i] + "\n"
                    + "Status: "
                    + (Main.available[i] ? "Available" : "Borrowed"),
                    1
                );

                return;
            }
        }

        message("Book not found.", 2);
    }
    private void borrowDialog() {
        JTextField id = field(16);
        JTextField member = field(16);
        Object[] form = {
            "Book ID:", id,
            "Member ID:", member
        };
        if (JOptionPane.showConfirmDialog(
                this, form, "Borrow Book",
                JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;
        String bid = id.getText().trim();
        String mid = member.getText().trim();
        if (bid.isEmpty() || mid.isEmpty()) {
            message("Both fields are required.", 2);
            return;
        }
        boolean mf = false;
        for (int i = 0; i < Main.memberCount; i++) {
            if (Main.memberId[i].equals(mid)) {
                mf = true;
                break;
            }
        }
        if (!mf) {
            message("Member not found.", 2);
            return;
        }
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(bid)) {
                if (!Main.available[i]) {
                    message("Book is already borrowed.", 2);
                    return;
                }
                Main.available[i] = false;
                Main.borrowedBy[i] = mid;
                FileHandling.saveData();
                message("Book borrowed successfully.", 1);
                booksPanel();
                return;
            }
        }
        message("Book not found.", 2);
    }
    private void returnDialog() {
        JTextField id = field(16);
        JTextField member = field(16);
        Object[] form = {
            "Book ID:", id,
            "Member ID:", member
        };
        if (JOptionPane.showConfirmDialog(
                this, form, "Return Book",
                JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;
        String bid = id.getText().trim();
        String mid = member.getText().trim();
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(bid)) {
                if (Main.available[i]) {
                    message("Book is not borrowed.", 2);
                    return;
                }
                if (!Main.borrowedBy[i].equals(mid)) {
                    message(
                        "This book was borrowed by another member.", 2);
                    return;
                }
                Main.available[i] = true;
                Main.borrowedBy[i] = "";
                FileHandling.saveData();
                message("Book returned successfully.", 1);
                booksPanel();
                return;
            }
        }
        message("Book not found.", 2);
    }
    private void updateBookDialog(JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) {
            message("Select a book from the table first.", 2);
            return;
        }
        String id = (String) table.getValueAt(row, 0);
        int i = findBook(id);
        if (i < 0) return;
        if (!Main.available[i]) {
            message("Return the book before updating.", 2);
            return;
        }
        JTextField title = field(18);
        JTextField author = field(18);
        title.setText(Main.title[i]);
        author.setText(Main.author[i]);
        Object[] form = {
            "New title:", title,
            "New author:", author
        };
        if (JOptionPane.showConfirmDialog(
                this, form, "Update Book",
                JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;
        if (title.getText().trim().isEmpty()
                || author.getText().trim().isEmpty()) {
            message("Fields cannot be empty.", 2);
            return;
        }
        Main.title[i] = title.getText().trim();
        Main.author[i] = author.getText().trim();
        FileHandling.saveData();
        message("Book updated successfully.", 1);
        booksPanel();
    }
    private void deleteBookDialog(JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) {
            message("Select a book from the table first.", 2);
            return;
        }
        String id = (String) table.getValueAt(row, 0);
        int i = findBook(id);
        if (i < 0) return;
        if (!Main.available[i]) {
            message("Cannot delete a borrowed book.", 2);
            return;
        }
        if (JOptionPane.showConfirmDialog(
                this, "Delete book " + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION)
                != JOptionPane.YES_OPTION) return;
        for (int j = i; j < Main.bookCount - 1; j++) {
            Main.bookId[j] = Main.bookId[j + 1];
            Main.title[j] = Main.title[j + 1];
            Main.author[j] = Main.author[j + 1];
            Main.available[j] = Main.available[j + 1];
            Main.borrowedBy[j] = Main.borrowedBy[j + 1];
        }
        Main.bookCount--;
        Main.bookId[Main.bookCount] = null;
        Main.title[Main.bookCount] = null;
        Main.author[Main.bookCount] = null;
        Main.borrowedBy[Main.bookCount] = null;
        FileHandling.saveData();
        message("Book deleted successfully.", 1);
        booksPanel();
    }
    private int findBook(String id) {
        for (int i = 0; i < Main.bookCount; i++) {
            if (Main.bookId[i].equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
