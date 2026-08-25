import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class BusFareGUI extends JFrame {

    // Journey fields
    private JTextField passengerCountField;
    private JTextField fromField;
    private JTextField toField;
    private JTextField distanceField;

    private JComboBox<String> busTypeBox;

    // Passenger panel
    private JPanel passengerPanel;

    // Dynamic passenger fields
    private ArrayList<JTextField> nameFields = new ArrayList<>();
    private ArrayList<JTextField> ageFields = new ArrayList<>();

    // Result labels
    private JLabel totalFareLabel;
    private JLabel passengerStatusLabel;

    // Main colors
    private final Color BLUE = new Color(18, 78, 125);
    private final Color LIGHT_BLUE = new Color(230, 241, 250);
    private final Color BACKGROUND = new Color(245, 248, 252);
    private final Color GREEN = new Color(35, 145, 95);

    public BusFareGUI() {

        setTitle("SmartBus - Ticket Fare Calculator");

        setSize(1000, 780);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel = new JPanel(new BorderLayout());

        mainPanel.setBackground(BACKGROUND);

        // =====================================================
        // HEADER
        // =====================================================

        JPanel header = new JPanel();

        header.setLayout(
                new BoxLayout(header, BoxLayout.Y_AXIS)
        );

        header.setBackground(BLUE);

        header.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel("SMARTBUS");

        title.setFont(
                new Font("Arial", Font.BOLD, 34)
        );

        title.setForeground(Color.WHITE);

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel subtitle =
                new JLabel(
                        "MULTI-PASSENGER TICKET FARE CALCULATOR"
                );

        subtitle.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        subtitle.setForeground(
                new Color(220, 235, 250)
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel tagline =
                new JLabel(
                        "Fast  |  Simple  |  Smart"
                );

        tagline.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        tagline.setForeground(Color.WHITE);

        tagline.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        header.add(title);

        header.add(
                Box.createVerticalStrut(5)
        );

        header.add(subtitle);

        header.add(
                Box.createVerticalStrut(6)
        );

        header.add(tagline);

        mainPanel.add(
                header,
                BorderLayout.NORTH
        );

        // =====================================================
        // CENTER
        // =====================================================

        JPanel centerPanel =
                new JPanel(new BorderLayout(15, 15));

        centerPanel.setBackground(BACKGROUND);

        centerPanel.setBorder(
                new EmptyBorder(15, 20, 10, 20)
        );

        // =====================================================
        // JOURNEY CARD
        // =====================================================

        RoundedPanel journeyCard =
                new RoundedPanel(Color.WHITE);

        journeyCard.setLayout(
                new GridBagLayout()
        );

        journeyCard.setBorder(
                new EmptyBorder(15, 20, 15, 20)
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(5, 8, 5, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;

        JLabel journeyTitle =
                new JLabel("Journey Details");

        journeyTitle.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        journeyTitle.setForeground(BLUE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;

        journeyCard.add(
                journeyTitle,
                gbc
        );

        gbc.gridwidth = 1;

        // Number of passengers

        addLabel(
                journeyCard,
                gbc,
                "Passengers",
                1,
                0
        );

        passengerCountField =
                createTextField(
                        "Number"
                );

        addComponent(
                journeyCard,
                gbc,
                passengerCountField,
                1,
                1
        );

        JButton addPassengerButton =
                createButton(
                        "ADD PASSENGERS",
                        BLUE
                );

        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.gridwidth = 2;

        journeyCard.add(
                addPassengerButton,
                gbc
        );

        gbc.gridwidth = 1;

        // From

        addLabel(
                journeyCard,
                gbc,
                "From",
                2,
                0
        );

        fromField =
                createTextField(
                        "Starting point"
                );

        addComponent(
                journeyCard,
                gbc,
                fromField,
                2,
                1
        );

        // To

        addLabel(
                journeyCard,
                gbc,
                "To",
                2,
                2
        );

        toField =
                createTextField(
                        "Destination"
                );

        addComponent(
                journeyCard,
                gbc,
                toField,
                2,
                3
        );

        // Distance

        addLabel(
                journeyCard,
                gbc,
                "Distance (km)",
                3,
                0
        );

        distanceField =
                createTextField(
                        "Distance"
                );

        addComponent(
                journeyCard,
                gbc,
                distanceField,
                3,
                1
        );

        // Bus type

        addLabel(
                journeyCard,
                gbc,
                "Bus Type",
                3,
                2
        );

        busTypeBox =
                new JComboBox<>(
                        new String[]{
                                "Ordinary",
                                "Express",
                                "AC Bus"
                        }
                );

        busTypeBox.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        addComponent(
                journeyCard,
                gbc,
                busTypeBox,
                3,
                3
        );

        centerPanel.add(
                journeyCard,
                BorderLayout.NORTH
        );

        // =====================================================
        // PASSENGER CARD
        // =====================================================

        RoundedPanel passengerCard =
                new RoundedPanel(Color.WHITE);

        passengerCard.setLayout(
                new BorderLayout()
        );

        JLabel passengerTitle =
                new JLabel(
                        "  Passenger Details"
                );

        passengerTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        19
                )
        );

        passengerTitle.setForeground(BLUE);

        passengerTitle.setBorder(
                new EmptyBorder(
                        10,
                        10,
                        5,
                        10
                )
        );

        passengerCard.add(
                passengerTitle,
                BorderLayout.NORTH
        );

        passengerPanel =
                new JPanel();

        passengerPanel.setLayout(
                new BoxLayout(
                        passengerPanel,
                        BoxLayout.Y_AXIS
                )
        );

        passengerPanel.setBackground(
                Color.WHITE
        );

        JLabel instruction =
                new JLabel(
                        "Enter number of passengers and click ADD PASSENGERS"
                );

        instruction.setFont(
                new Font(
                        "Arial",
                        Font.ITALIC,
                        13
                )
        );

        instruction.setForeground(
                Color.GRAY
        );

        instruction.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        passengerPanel.add(
                Box.createVerticalStrut(15)
        );

        passengerPanel.add(instruction);

        passengerPanel.add(
                Box.createVerticalGlue()
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        passengerPanel
                );

        scrollPane.setBorder(null);

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(12);

        passengerCard.add(
                scrollPane,
                BorderLayout.CENTER
        );

        centerPanel.add(
                passengerCard,
                BorderLayout.CENTER
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        // =====================================================
        // BOTTOM PANEL
        // =====================================================

        JPanel bottomPanel =
                new JPanel();

        bottomPanel.setLayout(
                new BoxLayout(
                        bottomPanel,
                        BoxLayout.Y_AXIS
                )
        );

        bottomPanel.setBackground(BACKGROUND);

        // Buttons

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                8
                        )
                );

        buttonPanel.setBackground(BACKGROUND);

        JButton calculateButton =
                createButton(
                        "CALCULATE FARE",
                        BLUE
                );

        JButton receiptButton =
                createButton(
                        "VIEW TICKET",
                        GREEN
                );

        JButton resetButton =
                createButton(
                        "RESET",
                        new Color(
                                100,
                                105,
                                110
                        )
                );

        buttonPanel.add(
                calculateButton
        );

        buttonPanel.add(
                receiptButton
        );

        buttonPanel.add(
                resetButton
        );

        bottomPanel.add(buttonPanel);

        // Status

        passengerStatusLabel =
                new JLabel(
                        "Ready to calculate your journey"
                );

        passengerStatusLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        passengerStatusLabel.setForeground(
                Color.GRAY
        );

        passengerStatusLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        bottomPanel.add(
                passengerStatusLabel
        );

        // Total fare

        totalFareLabel =
                new JLabel(
                        "TOTAL FARE: Rs. 0.00"
                );

        totalFareLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        27
                )
        );

        totalFareLabel.setForeground(BLUE);

        totalFareLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        bottomPanel.add(
                Box.createVerticalStrut(4)
        );

        bottomPanel.add(
                totalFareLabel
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        // =====================================================
        // BUTTON ACTIONS
        // =====================================================

        addPassengerButton.addActionListener(
                e -> createPassengerFields()
        );

        calculateButton.addActionListener(
                e -> calculateFare()
        );

        receiptButton.addActionListener(
                e -> showReceipt()
        );

        resetButton.addActionListener(
                e -> reset()
        );

        add(mainPanel);

        setVisible(true);
    }

    // =========================================================
    // CREATE PASSENGER FIELDS
    // =========================================================

    private void createPassengerFields() {

        try {

            String value =
                    passengerCountField
                            .getText()
                            .trim();

            if (value.isEmpty()) {

                showError(
                        "Enter the number of passengers."
                );

                return;
            }

            int number =
                    Integer.parseInt(value);

            if (number < 1 || number > 20) {

                showError(
                        "Please enter between 1 and 20 passengers."
                );

                return;
            }

            passengerPanel.removeAll();

            nameFields.clear();

            ageFields.clear();

            // Header row

            JPanel header =
                    new JPanel(
                            new GridLayout(
                                    1,
                                    3,
                                    10,
                                    5
                            )
                    );

            header.setBackground(LIGHT_BLUE);

            header.setBorder(
                    new EmptyBorder(
                            8,
                            10,
                            8,
                            10
                    )
            );

            JLabel no =
                    createHeaderLabel("PASSENGER");

            JLabel name =
                    createHeaderLabel("NAME");

            JLabel age =
                    createHeaderLabel("AGE");

            header.add(no);
            header.add(name);
            header.add(age);

            passengerPanel.add(header);

            for (int i = 1; i <= number; i++) {

                JPanel card =
                        new JPanel(
                                new GridLayout(
                                        1,
                                        3,
                                        10,
                                        5
                                )
                        );

                card.setBackground(
                        i % 2 == 0
                                ? new Color(
                                250,
                                252,
                                255
                        )
                                : Color.WHITE
                );

                card.setBorder(
                        new EmptyBorder(
                                8,
                                10,
                                8,
                                10
                        )
                );

                JLabel passengerNumber =
                        new JLabel(
                                "Passenger " + i
                        );

                passengerNumber.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                13
                        )
                );

                passengerNumber.setForeground(
                        BLUE
                );

                JTextField nameField =
                        createTextField(
                                "Enter name"
                        );

                JTextField ageField =
                        createTextField(
                                "Age"
                        );

                card.add(
                        passengerNumber
                );

                card.add(nameField);

                card.add(ageField);

                passengerPanel.add(card);

                nameFields.add(nameField);

                ageFields.add(ageField);
            }

            passengerPanel.revalidate();

            passengerPanel.repaint();

            passengerStatusLabel.setText(
                    number
                            + " passenger(s) added successfully"
            );

        }
        catch (NumberFormatException e) {

            showError(
                    "Number of passengers must be a number.\n"
                            + "Example: 3"
            );
        }
    }

    // =========================================================
    // CALCULATE FARE
    // =========================================================

    private void calculateFare() {

        try {

            if (nameFields.isEmpty()) {

                showError(
                        "First add the passengers."
                );

                return;
            }

            String from =
                    fromField.getText().trim();

            String to =
                    toField.getText().trim();

            if (from.isEmpty() ||
                    to.isEmpty()) {

                showError(
                        "Please enter From and To."
                );

                return;
            }

            double distance =
                    Double.parseDouble(
                            distanceField
                                    .getText()
                                    .trim()
                    );

            if (distance <= 0) {

                showError(
                        "Distance must be greater than 0."
                );

                return;
            }

            String busType =
                    busTypeBox
                            .getSelectedItem()
                            .toString();

            // Create BusTicket object
            BusTicket ticket =
                    new BusTicket(
                            from,
                            to,
                            distance,
                            busType
                    );

            // Base fare
            double farePerPassenger =
                    ticket.calculateBusFare();

            double totalFare = 0;

            int freePassengers = 0;
            int discountedPassengers = 0;

            // Process every passenger
            for (int i = 0;
                 i < nameFields.size();
                 i++) {

                String name =
                        nameFields
                                .get(i)
                                .getText()
                                .trim();

                String ageText =
                        ageFields
                                .get(i)
                                .getText()
                                .trim();

                if (name.isEmpty()) {

                    showError(
                            "Enter name for Passenger "
                                    + (i + 1)
                    );

                    return;
                }

                if (ageText.isEmpty()) {

                    showError(
                            "Enter age for Passenger "
                                    + (i + 1)
                    );

                    return;
                }

                int age =
                        Integer.parseInt(
                                ageText
                        );

                if (age < 0 || age > 120) {

                    showError(
                            "Enter a valid age for Passenger "
                                    + (i + 1)
                    );

                    return;
                }

                // Create Passenger object
                Passenger passenger =
                        new Passenger(
                                name,
                                age
                        );

                double finalFare =
                        passenger
                                .calculateDiscountedFare(
                                        farePerPassenger
                                );

                totalFare += finalFare;

                if (age < 5) {
                    freePassengers++;
                }
                else if (age <= 12 ||
                        age >= 60) {
                    discountedPassengers++;
                }
            }

            // Display result
            totalFareLabel.setText(
                    String.format(
                            "TOTAL FARE: Rs. %.2f",
                            totalFare
                    )
            );

            passengerStatusLabel.setText(
                    "Route: "
                            + from
                            + " -> "
                            + to
                            + "  |  "
                            + nameFields.size()
                            + " passenger(s)"
                            + "  |  "
                            + "Discounted: "
                            + discountedPassengers
                            + "  |  Free: "
                            + freePassengers
            );

        }
        catch (NumberFormatException e) {

            showError(
                    "Age and Distance must contain numbers."
            );
        }
    }

    // =========================================================
    // VIEW TICKET
    // =========================================================

    private void showReceipt() {

        try {

            if (nameFields.isEmpty()) {

                showError(
                        "First add passengers and calculate fare."
                );

                return;
            }

            String from =
                    fromField.getText().trim();

            String to =
                    toField.getText().trim();

            double distance =
                    Double.parseDouble(
                            distanceField
                                    .getText()
                                    .trim()
                    );

            String busType =
                    busTypeBox
                            .getSelectedItem()
                            .toString();

            BusTicket ticket =
                    new BusTicket(
                            from,
                            to,
                            distance,
                            busType
                    );

            double farePerPassenger =
                    ticket.calculateBusFare();

            double totalFare = 0;

            StringBuilder receipt =
                    new StringBuilder();

            receipt.append(
                    "====================================\n"
            );

            receipt.append(
                    "             SMARTBUS\n"
            );

            receipt.append(
                    "          TICKET RECEIPT\n"
            );

            receipt.append(
                    "====================================\n"
            );

            receipt.append(
                    "From       : "
                            + from
                            + "\n"
            );

            receipt.append(
                    "To         : "
                            + to
                            + "\n"
            );

            receipt.append(
                    "Distance   : "
                            + distance
                            + " km\n"
            );

            receipt.append(
                    "Bus Type   : "
                            + busType
                            + "\n"
            );

            receipt.append(
                    "------------------------------------\n"
            );

            receipt.append(
                    "PASSENGERS\n"
            );

            receipt.append(
                    "------------------------------------\n"
            );

            for (int i = 0;
                 i < nameFields.size();
                 i++) {

                String name =
                        nameFields
                                .get(i)
                                .getText()
                                .trim();

                int age =
                        Integer.parseInt(
                                ageFields
                                        .get(i)
                                        .getText()
                                        .trim()
                        );

                Passenger passenger =
                        new Passenger(
                                name,
                                age
                        );

                double fare =
                        passenger
                                .calculateDiscountedFare(
                                        farePerPassenger
                                );

                totalFare += fare;

                receipt.append(
                        (i + 1)
                                + ". "
                                + name
                                + " | Age: "
                                + age
                                + " | "
                                + passenger
                                .getDiscountText()
                                + " | Rs. "
                                + String.format(
                                        "%.2f",
                                        fare
                                )
                                + "\n"
                );
            }

            receipt.append(
                    "------------------------------------\n"
            );

            receipt.append(
                    String.format(
                            "TOTAL FARE : Rs. %.2f\n",
                            totalFare
                    )
            );

            receipt.append(
                    "====================================\n"
            );

            receipt.append(
                    "       Thank you for travelling!\n"
            );

            receipt.append(
                    "===================================="
            );

            JTextArea receiptArea =
                    new JTextArea(
                            receipt.toString()
                    );

            receiptArea.setFont(
                    new Font(
                            "Monospaced",
                            Font.PLAIN,
                            13
                    )
            );

            receiptArea.setEditable(false);

            receiptArea.setBackground(
                    new Color(
                            248,
                            250,
                            252
                    )
            );

            JOptionPane.showMessageDialog(
                    this,
                    new JScrollPane(
                            receiptArea
                    ),
                    "SmartBus Ticket",
                    JOptionPane.INFORMATION_MESSAGE
            );

        }
        catch (Exception e) {

            showError(
                    "Please enter all passenger details correctly."
            );
        }
    }

    // =========================================================
    // RESET
    // =========================================================

    private void reset() {

        passengerCountField.setText("");

        fromField.setText("");

        toField.setText("");

        distanceField.setText("");

        busTypeBox.setSelectedIndex(0);

        nameFields.clear();

        ageFields.clear();

        passengerPanel.removeAll();

        JLabel instruction =
                new JLabel(
                        "Enter number of passengers and click ADD PASSENGERS"
                );

        instruction.setFont(
                new Font(
                        "Arial",
                        Font.ITALIC,
                        13
                )
        );

        instruction.setForeground(
                Color.GRAY
        );

        instruction.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        passengerPanel.add(
                Box.createVerticalStrut(15)
        );

        passengerPanel.add(
                instruction
        );

        passengerPanel.revalidate();

        passengerPanel.repaint();

        totalFareLabel.setText(
                "TOTAL FARE: Rs. 0.00"
        );

        passengerStatusLabel.setText(
                "Ready to calculate your journey"
        );
    }

    // =========================================================
    // CREATE TEXT FIELD
    // =========================================================

    private JTextField createTextField(
            String tooltip) {

        JTextField field =
                new JTextField();

        field.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        field.setToolTipText(tooltip);

        field.setPreferredSize(
                new Dimension(
                        180,
                        34
                )
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        195,
                                        210,
                                        225
                                )
                        ),
                        BorderFactory.createEmptyBorder(
                                5,
                                9,
                                5,
                                9
                        )
                )
        );

        return field;
    }

    // =========================================================
    // CREATE BUTTON
    // =========================================================

    private JButton createButton(
            String text,
            Color color) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setPreferredSize(
                new Dimension(
                        175,
                        40
                )
        );

        return button;
    }

    // =========================================================
    // ADD LABEL
    // =========================================================

    private void addLabel(
            JPanel panel,
            GridBagConstraints gbc,
            String text,
            int row,
            int column) {

        gbc.gridx = column;

        gbc.gridy = row;

        gbc.weightx = 0.2;

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        label.setForeground(
                new Color(
                        55,
                        65,
                        75
                )
        );

        panel.add(
                label,
                gbc
        );
    }

    // =========================================================
    // ADD COMPONENT
    // =========================================================

    private void addComponent(
            JPanel panel,
            GridBagConstraints gbc,
            JComponent component,
            int row,
            int column) {

        gbc.gridx = column;

        gbc.gridy = row;

        gbc.weightx = 0.3;

        panel.add(
                component,
                gbc
        );
    }

    // =========================================================
    // HEADER LABEL
    // =========================================================

    private JLabel createHeaderLabel(
            String text) {

        JLabel label =
                new JLabel(
                        text,
                        SwingConstants.CENTER
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        label.setForeground(BLUE);

        return label;
    }

    // =========================================================
    // ERROR
    // =========================================================

    private void showError(
            String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "SmartBus",
                JOptionPane.WARNING_MESSAGE
        );
    }

    // =========================================================
    // ROUNDED PANEL
    // =========================================================

    static class RoundedPanel
            extends JPanel {

        private Color color;

        public RoundedPanel(Color color) {

            this.color = color;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(
                Graphics g) {

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    20,
                    20
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // =========================================================
    // MAIN
    // =========================================================

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                () -> new BusFareGUI()
        );
    }
}