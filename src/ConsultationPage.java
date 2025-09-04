import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class ConsultationPage extends JFrame {
    private JLabel amountLabel;
    // Patient info as fields accessible to all methods
    private final String patientName = "Sanika Sutar";
    private final String phoneNumber = "9175864026";

    private int videoFee = 599;
    private int audioFee = 549;
    private int chatFee = 399;

    public ConsultationPage(String dName, String dSpecialization) {
        setTitle("Consultation Booking");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Background panel with gradient
        JPanel contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(230, 245, 255);
                Color color2 = new Color(200, 230, 255);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        setContentPane(contentPanel);


        // Patient and doctor Info panel
        JPanel patientDoctorPanel = new JPanel();
        patientDoctorPanel.setLayout(new BoxLayout(patientDoctorPanel, BoxLayout.Y_AXIS));
        patientDoctorPanel.setBackground(new Color(255, 255, 255, 200));
        patientDoctorPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(100, 150, 255), 2, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        patientDoctorPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel patientNameLabel = new JLabel(
                "<html><b>Patient Name:</b><br>" + patientName + "</html>"
        );
        patientNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        patientNameLabel.setForeground(new Color(40, 60, 100));

        JLabel patientPhoneLabel = new JLabel(
                "<html><b>Phone Number:</b><br>" + phoneNumber + "</html>"
        );
        patientPhoneLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        patientPhoneLabel.setForeground(new Color(40, 60, 100));

        JLabel doctorNameLabel = new JLabel(
                "<html><b>Doctor Name and Specialization:</b> <br>" + dName + " " + dSpecialization + "</html>"
        );
        doctorNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        doctorNameLabel.setForeground(new Color(40, 60, 100));


//        patientDoctorPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        patientDoctorPanel.add(patientNameLabel);
        patientDoctorPanel.add(Box.createRigidArea(new Dimension(0, 10))); // space between labels
        patientDoctorPanel.add(patientPhoneLabel);
        patientDoctorPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        patientDoctorPanel.add(doctorNameLabel);

        contentPanel.add(patientDoctorPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // Mode selection panel
        JPanel modePanel = new JPanel();
        modePanel.setLayout(new BoxLayout(modePanel, BoxLayout.Y_AXIS)); // vertical layout

// Set border like patientDoctorPanel (line + padding)
        modePanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(100, 150, 255), 2, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        modePanel.setBackground(new Color(255, 255, 255, 220));
        modePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

// Label on top (instead of titled border)
        JLabel titleLabel = new JLabel("Preferred Mode of Consultation");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(new Color(40, 60, 100));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        modePanel.add(titleLabel);
        modePanel.add(Box.createRigidArea(new Dimension(0, 10))); // space between label and radios

// Panel for radio buttons with FlowLayout (horizontal)
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 10));
        radioPanel.setOpaque(false); // transparent background

        JRadioButton videoBtn = createStyledRadioButton("🎥 Video");
        JRadioButton audioBtn = createStyledRadioButton("🎧 Audio");
        JRadioButton chatBtn = createStyledRadioButton("💬 Chat");

        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(videoBtn);
        modeGroup.add(audioBtn);
        modeGroup.add(chatBtn);

        radioPanel.add(videoBtn);
        radioPanel.add(audioBtn);
        radioPanel.add(chatBtn);

        modePanel.add(radioPanel);

        contentPanel.add(modePanel);


        contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));

        // Bill summary label
        amountLabel = new JLabel("Consultation Fee: ₹0");
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        amountLabel.setForeground(new Color(10, 70, 140));
        amountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        amountLabel.setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));
        contentPanel.add(amountLabel);

        contentPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        // Pay button
        JButton payBtn = new JButton("Proceed to Pay");
        payBtn.setBackground(new Color(111, 83, 214));
        payBtn.setForeground(Color.WHITE);
        payBtn.setFocusPainted(false);
        payBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        payBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        payBtn.setPreferredSize(new Dimension(170, 45));
        payBtn.setMaximumSize(new Dimension(170, 45));
//        payBtn.setBorder(new RoundedBorder(20));

        payBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                payBtn.setForeground(Color.black);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                payBtn.setForeground(Color.white);
            }
        });

        // Pay button action - validation + confirmation + payment frame
        payBtn.addActionListener(e -> {
            if (!videoBtn.isSelected() && !audioBtn.isSelected() && !chatBtn.isSelected()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select a consultation mode before proceeding to pay.",
                        "Selection Required",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int fee = 0;
            if (videoBtn.isSelected()) fee = videoFee;
            else if (audioBtn.isSelected()) fee = audioFee;
            else if (chatBtn.isSelected()) fee = chatFee;

            String message = String.format(
                    "Patient Name: %s\nPhone Number: %s\nTotal Fee: ₹%d\n\nDo you want to proceed?",
                    patientName, phoneNumber, fee
            );

            int option = JOptionPane.showConfirmDialog(
                    this,
                    message,
                    "Confirm Payment",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.INFORMATION_MESSAGE
            );

            if (option == JOptionPane.YES_OPTION) {
                new PaymentFrame(fee);
            }
        });

        contentPanel.add(payBtn);

        // Update fee label when mode changes
        ActionListener updatePrice = e -> {
            if (videoBtn.isSelected()) {
                amountLabel.setText("Consultation Fee: ₹" + videoFee);
            } else if (audioBtn.isSelected()) {
                amountLabel.setText("Consultation Fee: ₹" + audioFee);
            } else if (chatBtn.isSelected()) {
                amountLabel.setText("Consultation Fee: ₹" + chatFee);
            } else {
                amountLabel.setText("Consultation Fee: ₹0");
            }
        };

        videoBtn.addActionListener(updatePrice);
        audioBtn.addActionListener(updatePrice);
        chatBtn.addActionListener(updatePrice);

        setVisible(true);
    }

    // Create styled radio button with emoji in text
    private JRadioButton createStyledRadioButton(String text) {
        JRadioButton rb = new JRadioButton(text);
        rb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        rb.setForeground(new Color(30, 60, 110));
        return rb;
    }

    // Rounded border class for buttons
    static class RoundedBorder extends AbstractBorder {
        private final int radius;

        RoundedBorder(int radius) {
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(new Color(180, 0, 0));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(x + 1, y + 1, width - 3, height - 3, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.top = insets.right = insets.bottom = radius / 2;
            return insets;
        }
    }

    // Dummy payment frame
    class PaymentFrame extends JFrame {
        public PaymentFrame(int amount) {
            setTitle("Payment");
            setSize(450, 450);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            // Main content panel with gradient background
            JPanel contentPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    Color color1 = new Color(240, 245, 255);
                    Color color2 = new Color(210, 220, 255);
                    GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                    g2d.setPaint(gp);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            };
            contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
            setContentPane(contentPanel);

            // Amount label with styling
            JLabel amountLabel = new JLabel("Amount to Pay: ₹" + amount);
            amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
            amountLabel.setForeground(new Color(30, 60, 110));
            amountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            contentPanel.add(amountLabel);
            contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

            // Payment method panel with titled border
            JPanel paymentMethodPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
            paymentMethodPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
            paymentMethodPanel.setBackground(new Color(255, 255, 255, 220));
            paymentMethodPanel.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(new Color(100, 130, 255), 2, true),
                    "Select Payment Method",
                    TitledBorder.LEADING,
                    TitledBorder.TOP,
                    new Font("Segoe UI", Font.BOLD, 14),
                    new Color(30, 60, 110)
            ));

            JRadioButton cardPayment = new JRadioButton("Card Payment");
            cardPayment.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            cardPayment.setForeground(new Color(30, 60, 110));
            JRadioButton codPayment = new JRadioButton("Cash on Delivery");
            codPayment.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            codPayment.setForeground(new Color(30, 60, 110));
            ButtonGroup paymentGroup = new ButtonGroup();
            paymentGroup.add(cardPayment);
            paymentGroup.add(codPayment);
            cardPayment.setSelected(true);

            paymentMethodPanel.add(cardPayment);
            paymentMethodPanel.add(codPayment);
            contentPanel.add(paymentMethodPanel);
            contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

            // Card details panel with white background and padding
            JPanel cardDetailsPanel = new JPanel();
            cardDetailsPanel.setLayout(new BoxLayout(cardDetailsPanel, BoxLayout.Y_AXIS));
            cardDetailsPanel.setBackground(new Color(255, 255, 255, 230));
            cardDetailsPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(100, 130, 255), 2, true),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
            ));
            cardDetailsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            cardDetailsPanel.add(createInputLabel("Card Number:"));
            JTextField cardNumberField = createStyledTextField();
            cardDetailsPanel.add(cardNumberField);

            cardDetailsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            cardDetailsPanel.add(createInputLabel("Expiry Date (MM/YY):"));
            JTextField expiryField = createStyledTextField();
            cardDetailsPanel.add(expiryField);

            cardDetailsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            cardDetailsPanel.add(createInputLabel("CVV:"));
            JPasswordField cvvField = createStyledPasswordField();
            cardDetailsPanel.add(cvvField);

            cardDetailsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            cardDetailsPanel.add(createInputLabel("Name on Card:"));
            JTextField nameField = createStyledTextField();
            cardDetailsPanel.add(nameField);

            contentPanel.add(cardDetailsPanel);

            // Toggle visibility of cardDetailsPanel
            ActionListener toggleCardDetails = e -> {
                boolean isCard = cardPayment.isSelected();
                cardDetailsPanel.setVisible(isCard);
                pack();
            };
            cardPayment.addActionListener(toggleCardDetails);
            codPayment.addActionListener(toggleCardDetails);

            // Pay button with styling and hover effect
            JButton payButton = new JButton("Pay Now");
            payButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            payButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
//            payButton.setBackground(new Color(30, 90, 220));
            payButton.setForeground(Color.WHITE);
            payButton.setBackground(new Color(111, 83, 214));
            payButton.setFocusPainted(false);
//            payButton.setBorder(new RoundedBorder(15));
            payButton.setPreferredSize(new Dimension(140, 40));
            payButton.setMaximumSize(new Dimension(140, 40));

            payButton.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    payButton.setForeground(Color.black);
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    payButton.setForeground(Color.white);
                }
            });

            payButton.addActionListener(e -> {
                if (cardPayment.isSelected()) {
                    // Validate card details
                    if (cardNumberField.getText().trim().isEmpty() ||
                            expiryField.getText().trim().isEmpty() ||
                            cvvField.getPassword().length == 0 ||
                            nameField.getText().trim().isEmpty()) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Please fill in all payment details.",
                                "Incomplete Information",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    JOptionPane.showMessageDialog(
                            this,
                            "Card payment successful!\nThank you for your consultation.",
                            "Payment Confirmation",
                            JOptionPane.INFORMATION_MESSAGE);
                    dispose();

                    // Open Landing screen after card payment
                    SwingUtilities.invokeLater(() -> {
                        new FeedbackPage().setVisible(true);
                    });

                } else {
                    // COD selected
                    JOptionPane.showMessageDialog(
                            this,
                            "You have selected Cash on Delivery.\nPlease keep the amount ready at the time of consultation.",
                            "Cash on Delivery Selected",
                            JOptionPane.INFORMATION_MESSAGE);

                    dispose();

                    // Open Landing screen after COD confirmation
                    SwingUtilities.invokeLater(() -> {
                        new FeedbackPage().setVisible(true);
                    });
                }
            });

            contentPanel.add(Box.createRigidArea(new Dimension(0, 25)));
            contentPanel.add(payButton);

            // Initially visible
            cardDetailsPanel.setVisible(true);
            pack();
            setVisible(true);
        }

        private JLabel createInputLabel(String text) {
            JLabel label = new JLabel(text);
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(new Color(30, 60, 110));
            return label;
        }

        private JTextField createStyledTextField() {
            JTextField tf = new JTextField();
            tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
            tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            tf.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(100, 130, 255), 1, true),
                    BorderFactory.createEmptyBorder(4, 8, 4, 8)
            ));
            return tf;
        }

        private JPasswordField createStyledPasswordField() {
            JPasswordField pf = new JPasswordField();
            pf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
            pf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            pf.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(100, 130, 255), 1, true),
                    BorderFactory.createEmptyBorder(4, 8, 4, 8)
            ));
            return pf;
        }

        // Rounded border class
        static class RoundedBorder extends AbstractBorder {
            private final int radius;

            RoundedBorder(int radius) {
                this.radius = radius;
            }

            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(70, 130, 220));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(x + 1, y + 1, width - 3, height - 3, radius, radius);
                g2.dispose();
            }

            @Override
            public Insets getBorderInsets(Component c) {
                return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
            }

            @Override
            public Insets getBorderInsets(Component c, Insets insets) {
                insets.left = insets.top = insets.right = insets.bottom = radius / 2;
                return insets;
            }
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConsultationPage("Dr. Danish Khan", "General Physician"));
    }
}
