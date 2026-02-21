import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {

    private Hotel hotel;
    private JTextField nameField, checkInField, checkOutField;
    private JComboBox<String> categoryBox;
    private JTextArea outputArea;

    public MainGUI() {

        hotel = new Hotel();

        setTitle("Hotel Reservation System");
        setSize(1500, 1250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= HEADER =================
        JLabel header = new JLabel("HOTEL RESERVATION SYSTEM", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 36));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(25, 50, 85));
        header.setPreferredSize(new Dimension(900, 100));
        add(header, BorderLayout.NORTH);

        // ================= CENTER PANEL =================
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(null);
        centerPanel.setBackground(new Color(60, 80, 100));

        Font labelFont = new Font("Arial", Font.BOLD, 20);
        Font fieldFont = new Font("Arial", Font.PLAIN, 18);

        JLabel nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(290, 50, 200, 30);
        nameLabel.setFont(labelFont);
        nameLabel.setForeground(Color.WHITE);
        centerPanel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(470, 50, 300, 35);
        nameField.setFont(fieldFont);
        centerPanel.add(nameField);

        JLabel categoryLabel = new JLabel("Room Category:");
        categoryLabel.setBounds(290, 110, 200, 30);
        categoryLabel.setFont(labelFont);
        categoryLabel.setForeground(Color.WHITE);
        centerPanel.add(categoryLabel);

        categoryBox = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});
        categoryBox.setBounds(470, 110, 300, 35);
        categoryBox.setFont(fieldFont);
        centerPanel.add(categoryBox);

        JLabel checkInLabel = new JLabel("Check-In Date:");
        checkInLabel.setBounds(290, 170, 200, 30);
        checkInLabel.setFont(labelFont);
        checkInLabel.setForeground(Color.WHITE);
        centerPanel.add(checkInLabel);

        checkInField = new JTextField();
        checkInField.setBounds(470, 170, 300, 35);
        checkInField.setFont(fieldFont);
        centerPanel.add(checkInField);

        JLabel checkOutLabel = new JLabel("Check-Out Date:");
        checkOutLabel.setBounds(290, 230, 200, 30);
        checkOutLabel.setFont(labelFont);
        checkOutLabel.setForeground(Color.WHITE);
        centerPanel.add(checkOutLabel);

        checkOutField = new JTextField();
        checkOutField.setBounds(470, 230, 300, 35);
        checkOutField.setFont(fieldFont);
        centerPanel.add(checkOutField);

        // ================= BUTTONS =================
        JButton searchBtn = createButton("Search Room", 100);
        JButton bookBtn = createButton("Book Room", 300);
        JButton cancelBtn = createButton("Cancel Reservation", 500);
        JButton viewBtn = createButton("View Reservation", 700);
        JButton refreshBtn = createButton("Refresh", 900);

        centerPanel.add(searchBtn);
        centerPanel.add(bookBtn);
        centerPanel.add(cancelBtn);
        centerPanel.add(viewBtn);
        centerPanel.add(refreshBtn);

        add(centerPanel, BorderLayout.CENTER);

        // ================= OUTPUT AREA =================
        outputArea = new JTextArea();
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setPreferredSize(new Dimension(1000, 220));
        add(scrollPane, BorderLayout.SOUTH);

        // ================= ACTIONS =================
        searchBtn.addActionListener(e -> {
            String category = (String) categoryBox.getSelectedItem();
            outputArea.setText(hotel.searchRoom(category));
        });

        bookBtn.addActionListener(e -> {
            outputArea.setText(hotel.bookRoom(
                    nameField.getText(),
                    (String) categoryBox.getSelectedItem(),
                    checkInField.getText(),
                    checkOutField.getText()
            ));
        });

        viewBtn.addActionListener(e -> {
            outputArea.setText(hotel.viewReservation(nameField.getText()));
        });

        cancelBtn.addActionListener(e -> {
            outputArea.setText(hotel.cancelReservation(nameField.getText()));
        });

        refreshBtn.addActionListener(e -> {
            nameField.setText("");
            checkInField.setText("");
            checkOutField.setText("");
            outputArea.setText("");
        });

        setVisible(true);
    }

    // ================= BUTTON STYLE METHOD =================
    private JButton createButton(String text, int xPosition) {

        JButton button = new JButton(text);
        button.setBounds(xPosition, 300, 150, 40);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(30, 144, 255));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }

    public static void main(String[] args) {
        new MainGUI();
    }
}