import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

// Importing necessary classes
import javax.swing.text.JTextComponent;
import javax.swing.border.AbstractBorder;

public class Cryptify {

    private static final String PASSWORD = "cryptify123";

    // Colors
    private static final Color BG_COLOR = new Color(18, 18, 18); // #121212 Dark Navy
    private static final Color NEON_GREEN = new Color(0, 255, 65); // #00FF41 Cyber Green
    private static final Color BUTTON_BLUE = new Color(33, 150, 243); // #2196F3 Blue Accent
    private static final Color TEXT_COLOR = Color.WHITE; // White text
    private static final Color ERROR_COLOR = new Color(255, 82, 82); // Light Red for errors
    private static final Color SUCCESS_COLOR = new Color(102, 187, 106); // Soft Green for success

    // Fonts
    private static final Font FONT_MONOSPACED = new Font("Consolas", Font.PLAIN, 14);
    private static final Font FONT_MONOSPACED_BOLD = new Font("Consolas", Font.BOLD, 14);
    private static final Font FONT_TITLE = new Font("Consolas", Font.BOLD, 24);

    private JFrame frame;
    private JPanel mainPanel;

    private CardLayout cardLayout;

    // Components for authentication
    private JPasswordField passwordField;
    private JLabel authMessageLabel;

    // Components for main menu
    private JButton btnEncrypt;
    private JButton btnDecrypt;
    private JButton btnHistory;
    private JButton btnExit;

    // Components for encryption/decryption panel
    private JLabel lblActionTitle;
    private JTextArea txtMessageInput;
    private JComboBox<String> methodComboBox;
    private JTextField keyInputField;
    private JLabel lblKeyInput;
    private JButton btnProcess;
    private JButton btnBack;

    // Components for history panel
    private JTextArea txtHistory;
    private JButton btnBackFromHistory;

    // To keep encryption/decryption history
    private ArrayList<String> history = new ArrayList<>();

    private boolean isEncryptingMode = true;

    public Cryptify() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Cryptify - Encryption Tool");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 450);
        frame.setLocationRelativeTo(null); // center on screen

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Build individual panels
        mainPanel.add(buildAuthPanel(), "auth");
        mainPanel.add(buildMenuPanel(), "menu");
        mainPanel.add(buildProcessPanel(), "process");
        mainPanel.add(buildHistoryPanel(), "history");

        frame.setContentPane(mainPanel);
        frame.setVisible(true);

        cardLayout.show(mainPanel, "auth");
    }

    // Authentication Panel
    private JPanel buildAuthPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_COLOR);
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel titleLabel = new JLabel("🔐 Cryptify");
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(NEON_GREEN);
        titleLabel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel instructionLabel = new JLabel("Enter password to access Cryptify:");
        instructionLabel.setFont(FONT_MONOSPACED);
        instructionLabel.setForeground(TEXT_COLOR);
        instructionLabel.setBorder(new EmptyBorder(0, 0, 10, 0));

        passwordField = new JPasswordField(20);
        styleInputField(passwordField);

        JButton loginButton = new JButton("Login");
        styleButton(loginButton, BUTTON_BLUE);
        loginButton.addActionListener(e -> authenticateUser());

        authMessageLabel = new JLabel(" ");
        authMessageLabel.setFont(FONT_MONOSPACED);
        authMessageLabel.setForeground(TEXT_COLOR);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(titleLabel, gbc);

        gbc.gridy++;
        panel.add(instructionLabel, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(0, 0, 10, 10);
        panel.add(passwordField, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(0, 0, 10, 0);
        panel.add(loginButton, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        panel.add(authMessageLabel, gbc);

        return panel;
    }

    // Main Menu Panel
    private JPanel buildMenuPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_COLOR);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(30, 100, 30, 100));

        JLabel welcomeLabel = new JLabel("Welcome to Cryptify");
        welcomeLabel.setFont(FONT_TITLE);
        welcomeLabel.setForeground(NEON_GREEN);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        panel.add(welcomeLabel);

        btnEncrypt = new JButton("Encrypt a message");
        btnDecrypt = new JButton("Decrypt a message");
        btnHistory = new JButton("View history");
        btnExit = new JButton("Exit");

        styleMenuButton(btnEncrypt);
        styleMenuButton(btnDecrypt);
        styleMenuButton(btnHistory);
        styleMenuButton(btnExit);

        btnEncrypt.addActionListener(e -> openProcessPanel(true));
        btnDecrypt.addActionListener(e -> openProcessPanel(false));
        btnHistory.addActionListener(e -> openHistoryPanel());
        btnExit.addActionListener(e -> System.exit(0));

        panel.add(btnEncrypt);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(btnDecrypt);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(btnHistory);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(btnExit);

        return panel;
    }

    // Encryption/Decryption Processing Panel
    private JPanel buildProcessPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        lblActionTitle = new JLabel("Encrypt Message");
        lblActionTitle.setFont(FONT_TITLE);
        lblActionTitle.setForeground(NEON_GREEN);

        JLabel lblMessage = new JLabel("Message:");
        lblMessage.setFont(FONT_MONOSPACED);
        lblMessage.setForeground(TEXT_COLOR);

        txtMessageInput = new JTextArea(5, 30);
        txtMessageInput.setLineWrap(true);
        txtMessageInput.setWrapStyleWord(true);
        txtMessageInput.setFont(FONT_MONOSPACED);
        txtMessageInput.setForeground(TEXT_COLOR);
        txtMessageInput.setBackground(BG_COLOR);
        txtMessageInput.setBorder(BorderFactory.createLineBorder(NEON_GREEN));

        JLabel lblMethod = new JLabel("Select Method:");
        lblMethod.setFont(FONT_MONOSPACED);
        lblMethod.setForeground(TEXT_COLOR);

        String[] methods = {
                "Caesar Cipher",
                "Vigenère Cipher",
                "XOR Cipher"
        };
        methodComboBox = new JComboBox<>(methods);
        methodComboBox.setFont(FONT_MONOSPACED);
        methodComboBox.setBackground(BG_COLOR);
        methodComboBox.setForeground(NEON_GREEN);

        lblKeyInput = new JLabel("Key:");
        lblKeyInput.setFont(FONT_MONOSPACED);
        lblKeyInput.setForeground(TEXT_COLOR);

        keyInputField = new JTextField(20);
        styleInputField(keyInputField);

        btnProcess = new JButton("Process");
        styleButton(btnProcess, BUTTON_BLUE);

        btnBack = new JButton("Back");
        styleButton(btnBack, BUTTON_BLUE);

        btnProcess.addActionListener(e -> processMessage());
        btnBack.addActionListener(e -> backToMenu());

        // Adding components with layout positions
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblActionTitle, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        panel.add(lblMessage, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.BOTH;
        JScrollPane scrollPane = new JScrollPane(txtMessageInput);
        panel.add(scrollPane, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblMethod, gbc);

        gbc.gridy++;
        panel.add(methodComboBox, gbc);

        gbc.gridy++;
        panel.add(lblKeyInput, gbc);

        gbc.gridy++;
        panel.add(keyInputField, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.NONE;
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.add(btnProcess);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonPanel.add(btnBack);
        panel.add(buttonPanel, gbc);

        return panel;
    }

    // History Panel
    private JPanel buildHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel historyTitle = new JLabel("Message History");
        historyTitle.setFont(FONT_TITLE);
        historyTitle.setForeground(NEON_GREEN);
        historyTitle.setHorizontalAlignment(SwingConstants.CENTER);
        historyTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(historyTitle, BorderLayout.NORTH);

        txtHistory = new JTextArea();
        txtHistory.setEditable(false);
        txtHistory.setBackground(Color.BLACK);
        txtHistory.setForeground(NEON_GREEN);
        txtHistory.setFont(FONT_MONOSPACED);
        txtHistory.setBorder(BorderFactory.createLineBorder(NEON_GREEN));
        txtHistory.setWrapStyleWord(true);
        txtHistory.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(txtHistory);
        panel.add(scrollPane, BorderLayout.CENTER);

        btnBackFromHistory = new JButton("Back");
        styleButton(btnBackFromHistory, BUTTON_BLUE);
        btnBackFromHistory.addActionListener(e -> backToMenu());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(BG_COLOR);
        bottomPanel.add(btnBackFromHistory);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void styleButton(JButton button, Color bg) {
        button.setBackground(bg);
        button.setForeground(TEXT_COLOR);
        button.setFont(FONT_MONOSPACED_BOLD);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Rounded corners
        button.setBorder(new RoundedBorder(10));
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bg.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bg);
            }
        });
    }

    private void styleMenuButton(JButton button) {
        styleButton(button, BUTTON_BLUE);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(200, 40));
    }

    private void styleInputField(JTextComponent textComponent) {
        textComponent.setBackground(Color.BLACK);
        textComponent.setForeground(NEON_GREEN);
        textComponent.setCaretColor(NEON_GREEN);
        textComponent.setFont(FONT_MONOSPACED);
        textComponent.setBorder(BorderFactory.createLineBorder(NEON_GREEN));
    }

    private void authenticateUser() {
        String inputPass = new String(passwordField.getPassword());
        if (inputPass.equals(PASSWORD)) {
            authMessageLabel.setText("Access granted!");
            authMessageLabel.setForeground(SUCCESS_COLOR);
            // Clear password field
            passwordField.setText("");
            // Show menu panel
            cardLayout.show(mainPanel, "menu");
        } else {
            authMessageLabel.setText("Incorrect password. Try again.");
            authMessageLabel.setForeground(ERROR_COLOR);
            passwordField.setText("");
        }
    }

    private void openProcessPanel(boolean encrypting) {
        this.isEncryptingMode = encrypting;
        lblActionTitle.setText(encrypting ? "Encrypt Message" : "Decrypt Message");
        txtMessageInput.setText("");
        keyInputField.setText("");
        methodComboBox.setSelectedIndex(0);
        lblKeyInput.setText("Key:");

        // Update key input label dynamically based on method
        methodComboBox.addActionListener(e -> updateKeyLabel());

        updateKeyLabel();

        cardLayout.show(mainPanel, "process");
    }

    private void updateKeyLabel() {
        int index = methodComboBox.getSelectedIndex();
        switch (index) {
            case 0: // Caesar
                lblKeyInput.setText("Key (number):");
                keyInputField.setText("");
                break;
            case 1: // Vigenere
                lblKeyInput.setText("Keyword (letters):");
                keyInputField.setText("");
                break;
            case 2: // XOR
                lblKeyInput.setText("Key (single char):");
                keyInputField.setText("");
                break;
        }
    }

    private void openHistoryPanel() {
        StringBuilder sb = new StringBuilder();
        if (history.isEmpty()) {
            sb.append("No history yet.");
        } else {
            int count = 1;
            for (String entry : history) {
                sb.append(count++).append(". ").append(entry).append("\n");
            }
        }
        txtHistory.setText(sb.toString());
        cardLayout.show(mainPanel, "history");
    }

    private void backToMenu() {
        cardLayout.show(mainPanel, "menu");
    }

    private void processMessage() {
        String message = txtMessageInput.getText().trim();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Messag3e cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int method = methodComboBox.getSelectedIndex();
        String keyInput = keyInputField.getText().trim();
        String result;
        try {
            switch (method) {
                case 0:
                    // Caesar cipher key must be integer
                    int caesarKey = Integer.parseInt(keyInput);
                    result = isEncryptingMode ? encryptCaesar(message, caesarKey) : decryptCaesar(message, caesarKey);
                    break;
                case 1:
                    if (!keyInput.matches("[a-zA-Z]+")) {
                        throw new IllegalArgumentException("Keyword must only contain letters.");
                    }
                    result = isEncryptingMode ? encryptVigenere(message, keyInput) : decryptVigenere(message, keyInput);
                    break;
                case 2:
                    if (keyInput.length() != 1) {
                        throw new IllegalArgumentException("XOR key must be a single character.");
                    }
                    char xorKey = keyInput.charAt(0);
                    result = isEncryptingMode ? encryptXOR(message, xorKey) : decryptXOR(message, xorKey);
                    break;
                default:
                    JOptionPane.showMessageDialog(frame, "Invalid method selected.", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid number format for key.", "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String action = isEncryptingMode ? "Encrypted" : "Decrypted";
        String historyEntry = action + " message: '" + message + "' -> '" + result + "'";
        history.add(historyEntry);
        JOptionPane.showMessageDialog(frame, action + " message:\n" + result, "Result",
                JOptionPane.INFORMATION_MESSAGE);
        txtMessageInput.setText("");
        keyInputField.setText("");
    }

    // Cipher implementations

    // Caesar Cipher
    public static String encryptCaesar(String text, int key) {
        StringBuilder result = new StringBuilder();
        key = key % 26;
        for (char character : text.toCharArray()) {
            if (Character.isUpperCase(character)) {
                char ch = (char) ((character + key - 65) % 26 + 65);
                result.append(ch);
            } else if (Character.isLowerCase(character)) {
                char ch = (char) ((character + key - 97) % 26 + 97);
                result.append(ch);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }

    public static String decryptCaesar(String text, int key) {
        return encryptCaesar(text, 26 - (key % 26));
    }

    // Vigenère Cipher
    public static String encryptVigenere(String text, String keyword) {
        StringBuilder result = new StringBuilder();
        keyword = keyword.toLowerCase();
        int keywordIndex = 0;
        for (char character : text.toCharArray()) {
            int keyChar = keyword.charAt(keywordIndex % keyword.length()) - 'a';
            if (Character.isUpperCase(character)) {
                char ch = (char) ((character + keyChar - 65) % 26 + 65);
                result.append(ch);
                keywordIndex++;
            } else if (Character.isLowerCase(character)) {
                char ch = (char) ((character + keyChar - 97) % 26 + 97);
                result.append(ch);
                keywordIndex++;
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }

    public static String decryptVigenere(String text, String keyword) {
        StringBuilder result = new StringBuilder();
        keyword = keyword.toLowerCase();
        int keywordIndex = 0;
        for (char character : text.toCharArray()) {
            int keyChar = keyword.charAt(keywordIndex % keyword.length()) - 'a';
            if (Character.isUpperCase(character)) {
                char ch = (char) ((character - keyChar - 65 + 26) % 26 + 65);
                result.append(ch);
                keywordIndex++;
            } else if (Character.isLowerCase(character)) {
                char ch = (char) ((character - keyChar - 97 + 26) % 26 + 97);
                result.append(ch);
                keywordIndex++;
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }

    // XOR Cipher
    public static String encryptXOR(String text, char key) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] ^= key;
        }
        return new String(chars);
    }

    public static String decryptXOR(String text, char key) {
        // XOR is symmetric
        return encryptXOR(text, key);
    }

    // Helper class for rounded borders
    static class RoundedBorder extends AbstractBorder {
        private final int radius;

        RoundedBorder(int radius) {
            this.radius = radius;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(NEON_GREEN);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }

        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius + 1, this.radius + 1, this.radius + 1, this.radius + 1);
        }

        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.top = insets.right = insets.bottom = this.radius + 1;
            return insets;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Cryptify::new);
    }
}
