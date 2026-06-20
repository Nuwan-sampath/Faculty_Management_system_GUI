import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Main extends JFrame {

    // Theme Colors
    private Color purpleColor = new Color(124, 58, 237);
    private Color lightGray = new Color(229, 231, 235);
    private Color darkText = new Color(55, 65, 81);

    // Cards for switching layouts
    private JPanel cardsPanel;
    private CardLayout cardLayout;

    // Headings that act as switch triggers
    private JLabel lblSignInTab1, lblSignUpTab1;
    private JLabel lblSignInTab2, lblSignUpTab2;

    public Main() {
        setTitle("Faculty Management System");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new GridLayout(1, 2)); // 50/50 split for Left and Right sides

        // =================================================================
        // LEFT SIDE: Universal Branding Panel (Stays fixed)
        // =================================================================
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(purpleColor);
        leftPanel.setLayout(new GridBagLayout());

        JPanel leftContent = new JPanel();
        leftContent.setBackground(purpleColor);
        leftContent.setLayout(new GridLayout(4, 1, 10, 10));

        JLabel lblLogo = new JLabel("🎓", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Arial", Font.PLAIN, 75));
        lblLogo.setForeground(Color.WHITE);

        JLabel lblTitle = new JLabel("Faculty Management System", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblFaculty = new JLabel("Faculty of Computing & Technology", SwingConstants.CENTER);
        lblFaculty.setFont(new Font("Arial", Font.BOLD, 14));
        lblFaculty.setForeground(Color.WHITE);

        JLabel lblSubtitle = new JLabel("Manage your academic journey", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSubtitle.setForeground(new Color(233, 213, 255));

        leftContent.add(lblLogo);
        leftContent.add(lblTitle);
        leftContent.add(lblFaculty);
        leftContent.add(lblSubtitle);
        leftPanel.add(leftContent);

        // =================================================================
        // RIGHT SIDE: Dynamic Panel using CardLayout
        // =================================================================
        cardLayout = new CardLayout();
        cardsPanel = new JPanel(cardLayout);

        JPanel signInCard = createSignInCard();
        JPanel signUpCard = createSignUpCard();

        cardsPanel.add(signInCard, "SIGN_IN");
        cardsPanel.add(signUpCard, "SIGN_UP");

        // Add both halves to the window frame
        add(leftPanel);
        add(cardsPanel);

        // Add click events to tabs to switch between screens
        addTabToggleListeners();
    }

    // ---------------------------------------------------------------------
    // SCREEN 1: Sign In Layout Panel
    // ---------------------------------------------------------------------
    private JPanel createSignInCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));
        panel.setLayout(new GridLayout(9, 1, 5, 5));

        // Tab Headers Row
        JPanel tabPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tabPanel.setBackground(Color.WHITE);

        lblSignInTab1 = new JLabel("Sign In");
        lblSignInTab1.setFont(new Font("Arial", Font.BOLD, 22));
        lblSignInTab1.setForeground(purpleColor);
        lblSignInTab1.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, purpleColor));
        lblSignInTab1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        lblSignUpTab1 = new JLabel("Sign Up");
        lblSignUpTab1.setFont(new Font("Arial", Font.BOLD, 22));
        lblSignUpTab1.setForeground(Color.LIGHT_GRAY);
        lblSignUpTab1.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        lblSignUpTab1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        tabPanel.add(lblSignInTab1);
        tabPanel.add(lblSignUpTab1);

        // Fields
        JLabel lblUser = new JLabel("Username");
        lblUser.setForeground(purpleColor);
        lblUser.setFont(new Font("Arial", Font.BOLD, 13));
        JTextField txtUser = new JTextField("Kumar Sangakkara");

        JLabel lblPass = new JLabel("Password");
        lblPass.setForeground(purpleColor);
        lblPass.setFont(new Font("Arial", Font.BOLD, 13));
        JPasswordField txtPass = new JPasswordField("••••••••••••••••");

        // Roles Row
        JLabel lblRole = new JLabel("Role");
        lblRole.setForeground(purpleColor);
        lblRole.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel rolePanel = createRoleRow(true, false, false);

        // Action Button
        JButton btnSubmit = new JButton("Sign In");
        btnSubmit.setBackground(purpleColor);
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 15));

        // Add items to panel structure
        panel.add(tabPanel);
        panel.add(lblUser);
        panel.add(txtUser);
        panel.add(lblPass);
        panel.add(txtPass);
        panel.add(lblRole);
        panel.add(rolePanel);
        panel.add(new JLabel("")); // Spacer block
        panel.add(btnSubmit);

        return panel;
    }

    // ---------------------------------------------------------------------
    // SCREEN 2: Sign Up Layout Panel
    // ---------------------------------------------------------------------
    private JPanel createSignUpCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 45, 25, 45));
        panel.setLayout(new GridLayout(11, 1, 3, 3)); // Extra slot for confirm password

        // Tab Headers Row
        JPanel tabPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tabPanel.setBackground(Color.WHITE);

        lblSignInTab2 = new JLabel("Sign In");
        lblSignInTab2.setFont(new Font("Arial", Font.BOLD, 22));
        lblSignInTab2.setForeground(Color.LIGHT_GRAY);
        lblSignInTab2.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 30));
        lblSignInTab2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        lblSignUpTab2 = new JLabel("Sign Up");
        lblSignUpTab2.setFont(new Font("Arial", Font.BOLD, 22));
        lblSignUpTab2.setForeground(purpleColor);
        lblSignUpTab2.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, purpleColor));
        lblSignUpTab2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        tabPanel.add(lblSignInTab2);
        tabPanel.add(lblSignUpTab2);

        // Fields
        JLabel lblUser = new JLabel("Username");
        lblUser.setForeground(purpleColor);
        lblUser.setFont(new Font("Arial", Font.BOLD, 13));
        JTextField txtUser = new JTextField("Kumar Sangakkara");

        JLabel lblPass = new JLabel("Password");
        lblPass.setForeground(purpleColor);
        lblPass.setFont(new Font("Arial", Font.BOLD, 13));
        JPasswordField txtPass = new JPasswordField("••••••••••••••••");

        JLabel lblConfirmPass = new JLabel("Confirm Password");
        lblConfirmPass.setForeground(purpleColor);
        lblConfirmPass.setFont(new Font("Arial", Font.BOLD, 13));
        JPasswordField txtConfirmPass = new JPasswordField("••••••••••••••••");

        // Roles Row
        JLabel lblRole = new JLabel("Role");
        lblRole.setForeground(purpleColor);
        lblRole.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel rolePanel = createRoleRow(true, false, false);

        // Action Button
        JButton btnSubmit = new JButton("Sign In"); // Matches your visual screenshot asset label text
        btnSubmit.setBackground(purpleColor);
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 15));

        // Add items to panel structure
        panel.add(tabPanel);
        panel.add(lblUser);
        panel.add(txtUser);
        panel.add(lblPass);
        panel.add(txtPass);
        panel.add(lblConfirmPass);
        panel.add(txtConfirmPass);
        panel.add(lblRole);
        panel.add(rolePanel);
        panel.add(new JLabel("")); // Spacer block
        panel.add(btnSubmit);

        return panel;
    }

    // ---------------------------------------------------------------------
    // Helper Row Builder for Role selection Buttons
    // ---------------------------------------------------------------------
    private JPanel createRoleRow(boolean adminActive, boolean studentActive, boolean lecturerActive) {
        JPanel rolePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        rolePanel.setBackground(Color.WHITE);

        JButton btnAdmin = new JButton("Admin");
        setupRoleButtonStyle(btnAdmin, adminActive);

        JButton btnStudent = new JButton("Student");
        setupRoleButtonStyle(btnStudent, studentActive);

        JButton btnLecturer = new JButton("Lecturer");
        setupRoleButtonStyle(btnLecturer, lecturerActive);

        rolePanel.add(btnAdmin);
        rolePanel.add(btnStudent);
        rolePanel.add(btnLecturer);

        return rolePanel;
    }

    private void setupRoleButtonStyle(JButton button, boolean isActive) {
        button.setPreferredSize(new Dimension(85, 28));
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setFocusPainted(false);
        if (isActive) {
            button.setBackground(purpleColor);
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(lightGray);
            button.setForeground(Color.GRAY);
        }
    }

    // ---------------------------------------------------------------------
    // Dynamic Action Controller (Interactivity between tabs)
    // ---------------------------------------------------------------------
    private void addTabToggleListeners() {
        // When on Sign In page and clicking "Sign Up" heading
        lblSignUpTab1.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                cardLayout.show(cardsPanel, "SIGN_UP");
            }
        });

        // When on Sign Up page and clicking "Sign In" heading
        lblSignInTab2.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                cardLayout.show(cardsPanel, "SIGN_IN");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}