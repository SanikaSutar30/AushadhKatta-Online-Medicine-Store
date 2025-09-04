
                import javax.swing.*;
                import java.awt.*;
                import java.awt.event.ActionEvent;
                import java.awt.event.ActionListener;
                import java.awt.event.ComponentAdapter;
                import java.awt.event.ComponentEvent;

                public class HealthTips extends JFrame {

    private boolean isChatVisible = false;  // Track chatbot visibility
    private JPanel chatbotPanel;
    Color deepForest = new Color(0, 51, 51);
    Font tahomaBold18 = new Font("Tahoma", Font.BOLD, 18);

    // Sidebar background color similar to your example
    Color sidebarBg = new Color(54, 69, 79);
    Font sidebarFont = new Font("Tahoma", Font.BOLD, 16);

    // Center panel to update with tips
    private JPanel contentPanel;

    // Custom JButton subclass for underline effect (same as before)
    class UnderlineButton extends JButton {
        private Color underlineColor = Color.BLACK;

        public UnderlineButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setFont(tahomaBold18);
            setForeground(deepForest);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(getText());

            int x = (getWidth() - textWidth) / 2;
            int y = (getHeight() + fm.getAscent()) / 2 + 2;

            g.setColor(underlineColor);
            int underlineHeight = 3;
            g.fillRect(x, y, textWidth, underlineHeight);
        }
    }

    public HealthTips() {
        setTitle("Health Tips - AushadhKatta");
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // === TOP PANEL WITH MENU BAR THAT TAKES FULL WIDTH ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        String[] menuItems = {
                "Buy Medicine", "Consult Doctor", "Health Tips",
                "Offers", "About Us", "Contact"
        };

        JPanel menuBar = new JPanel(new GridLayout(1, menuItems.length, 20, 0));

        for (String item : menuItems) {
            JButton btn;
            if (item.equals("Health Tips")) {
                btn = new UnderlineButton(item);
                btn.setForeground(deepForest);

                btn.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        btn.setForeground(deepForest);
                        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    }

                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        btn.setForeground(deepForest);
                    }
                });

                btn.addActionListener(e -> {
                    // Already on Health Tips page; no action
                });

            } else {
                btn = new JButton(item);
                btn.setForeground(Color.BLACK);
                btn.setFont(tahomaBold18);
                btn.setFocusPainted(false);
                btn.setContentAreaFilled(false);
                btn.setOpaque(false);
                btn.setBorderPainted(false);

                btn.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        btn.setForeground(deepForest);
                        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    }

                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        btn.setForeground(Color.BLACK);
                        btn.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                    }
                });

                // Action listeners for other pages
                if (item.equals("Buy Medicine")) {
                    btn.addActionListener(e -> {
                        Landing landing = new Landing();
                        landing.setVisible(true);
                        dispose();
                    });
                }
                if (item.equals("About Us")) {
                    btn.addActionListener(e -> {
                        AboutPage aboutPage = new AboutPage();
                        aboutPage.setVisible(true);
                        dispose();
                    });
                }
                if (item.equals("Offers")) {
                    btn.addActionListener(e -> {
                        OfferPage offerPage = new OfferPage();
 offerPage.setVisible(true);
                        dispose();
                    });
                }
                if (item.equals("Consult Doctor")) {
                    btn.addActionListener(e -> {
//                        DoctorPage doctorPage = new DoctorPage();
//                        doctorPage.setVisible(true);
                        dispose();
                    });
                }
                if (item.equals("Contact")) {
                    btn.addActionListener(e -> {
                        ContactPage contactPage = new ContactPage();
                        contactPage.setVisible(true);
                        dispose();
                    });
                }

            }
            menuBar.add(btn);
        }
        topPanel.add(menuBar, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // === SIDEBAR PANEL ===
        JPanel sidebar = new JPanel();
        sidebar.setBackground(sidebarBg);
        sidebar.setPreferredSize(new Dimension(300, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        String[] categories = {"Nutrition", "Exercise", "Mental Health", "Sleep", "Hygiene"};

        for (String cat : categories) {
            JButton btn = new JButton(cat);
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setForeground(Color.WHITE);
            btn.setFont(sidebarFont);
            btn.setFocusPainted(false);
            btn.setBackground(sidebarBg);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateContentPanel(cat);
                }
            });

            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(deepForest);
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(sidebarBg);
                }
            });

            sidebar.add(Box.createVerticalStrut(10));
            sidebar.add(btn);
        }

        add(sidebar, BorderLayout.WEST);

        // === MAIN CONTENT PANEL ===
        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);

        try {
            ImageIcon icon = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\Nutrition2.jpg");
            Image img = icon.getImage();

            int newHeight = 200;
            int newWidth = 400;
            Image scaledImg = img.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(scaledImg));
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel welcomeLabel = new JLabel("Select a category from the left to view health tips");
            welcomeLabel.setFont(new Font("Tahoma", Font.PLAIN, 24));
            welcomeLabel.setForeground(deepForest);
            welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel centerPanel = new JPanel();
            centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
            centerPanel.setOpaque(false);
            centerPanel.add(Box.createVerticalStrut(30));
            centerPanel.add(imageLabel);
            centerPanel.add(Box.createVerticalStrut(20));
            centerPanel.add(welcomeLabel);

            contentPanel.add(centerPanel, BorderLayout.CENTER);

        } catch (Exception e) {
            System.err.println("Default image failed to load: " + e.getMessage());
        }

        add(contentPanel, BorderLayout.CENTER);

        // --- Add chatbot button and panel ---
        setupChatbot();

        // Reposition chatbot elements on window resize
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                positionChatbotButton();
                positionChatbotPanel();
            }
        });
        setVisible(true);
    }

    // Method to update the center panel content when sidebar button is clicked
    private void updateContentPanel(String category) {
        contentPanel.removeAll();

        // Create a panel to hold the label and image (stacked vertically)
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        // Label
        JLabel label = new JLabel("Health Tips for: " + category);
        label.setFont(new Font("Tahoma", Font.BOLD, 26));
        label.setForeground(deepForest);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setHorizontalAlignment(SwingConstants.CENTER);

        topPanel.add(Box.createVerticalStrut(10)); // space at top
        topPanel.add(label);

        // Add image based on category
        String imagePath = null;
        if ("Nutrition".equals(category)) {
            imagePath = "E:\\MediMart\\Aushadh_Katta\\images\\Nutrition1.jpg";
        } else if ("Exercise".equals(category)) {
            imagePath = "E:\\MediMart\\Aushadh_Katta\\images\\Exercise2.jpg";
        } else if ("Mental Health".equals(category)) {
            imagePath = "E:\\MediMart\\Aushadh_Katta\\images\\MentalHealth2.jpg";
        } else if ("Sleep".equals(category)) {
            imagePath = "E:\\MediMart\\Aushadh_Katta\\images\\Sleep1.jpg";
        } else if ("Hygiene".equals(category)) {
            imagePath = "E:\\MediMart\\Aushadh_Katta\\images\\Hygiene2.jpg";
        }

        if (imagePath != null) {
            try {
                ImageIcon icon = new ImageIcon(imagePath);
                Image img = icon.getImage();

                int newHeight = 200;
                int newWidth = (int) ((double) icon.getIconWidth() / icon.getIconHeight() * newHeight);
                Image scaledImg = img.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
                JLabel picLabel = new JLabel(new ImageIcon(scaledImg));
                picLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

                topPanel.add(Box.createVerticalStrut(20));
                topPanel.add(picLabel);
                topPanel.add(Box.createVerticalStrut(20));
            } catch (Exception e) {
                System.err.println("Image not found or failed to load: " + e.getMessage());
            }
        }

        contentPanel.add(topPanel, BorderLayout.NORTH);

        // Center panel with text area
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);

        JTextArea tipsArea = new JTextArea();
        tipsArea.setEditable(false);
        tipsArea.setFont(new Font("Tahoma", Font.PLAIN, 18));
        tipsArea.setLineWrap(true);
        tipsArea.setWrapStyleWord(true);
        tipsArea.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 0));  // padding on left

        switch (category) {
            case "Nutrition":
                tipsArea.setText("• Eat a balanced diet with fruits and vegetables.\n\n" +
                        "• Drink plenty of water.\n\n" +
                        "• Avoid excessive sugar and processed foods.");
                break;
            case "Exercise":
                tipsArea.setText("• Aim for at least 30 minutes of moderate exercise daily.\n\n" +
                        "• Include both cardio and strength training.\n\n" +
                        "• Stretch before and after exercise.");
                break;
            case "Mental Health":
                tipsArea.setText("• Practice mindfulness and meditation.\n\n" +
                        "• Stay connected with friends and family.\n\n" +
                        "• Seek professional help if needed.");
                break;
            case "Sleep":
                tipsArea.setText("• Maintain a consistent sleep schedule.\n\n" +
                        "• Avoid screens before bedtime.\n\n" +
                        "• Create a comfortable sleep environment.");
                break;
            case "Hygiene":
                tipsArea.setText("• Wash your hands regularly.\n\n" +
                        "• Brush and floss your teeth twice daily.\n\n" +
                        "• Keep your living space clean.");
                break;
            default:
                tipsArea.setText("No tips available.");
        }

        JScrollPane scrollPane = new JScrollPane(tipsArea);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(centerPanel, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JButton chatbotButton;

    private void setupChatbot() {
        JLayeredPane layeredPane = getLayeredPane();

        // Chatbot Button
        chatbotButton = new JButton("FAQ's");
        chatbotButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
        chatbotButton.setOpaque(true);
        chatbotButton.setBorderPainted(true);
        chatbotButton.setFocusPainted(false);
        chatbotButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        layeredPane.add(chatbotButton, JLayeredPane.PALETTE_LAYER);

        // Chatbot Panel
        chatbotPanel = new JPanel();
        chatbotPanel.setLayout(new BorderLayout());
        chatbotPanel.setSize(280, 180);
        chatbotPanel.setBackground(Color.WHITE);
        chatbotPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        chatbotPanel.setVisible(false);

        JLabel header = new JLabel("💬 Need Help? (FAQs)");
        header.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        chatbotPanel.add(header, BorderLayout.NORTH);

        JTextArea faqText = new JTextArea();
        faqText.setEditable(false);
        faqText.setWrapStyleWord(true);
        faqText.setLineWrap(true);
        faqText.setText("""
1. How do I place an order?
→ Go to the home page, search the medicine, and click 'Add to cart'.

2. Can I upload a prescription?
→ Yes. Use the 'Upload Prescription' button on the main page.

3. How to contact customer support?
→ Submit your query in the Contact Us form.

4. Is home delivery available?
→ Yes, we deliver to most major cities within 24–48 hours.

5. What payment methods are accepted?
→ We accept UPI, credit/debit cards, net banking, and cash on delivery (COD).

6. Can I track my order?
→ Yes. After placing an order, go to 'My Orders' to view tracking details.

7. Are the medicines genuine?
→ Absolutely. We source all products from licensed and verified pharmacies.

8. How do I cancel an order?
→ Go to 'My Orders' and click 'Cancel' next to your active order.

9. Can I consult a doctor through the app?
→ Doctor consultations will be available soon. Stay tuned for updates!

10. Is there any discount on bulk purchases?
→ Yes, we offer discounts for bulk orders. Check the Offers section regularly.

11. How do I update my address?
→ Go to 'My Profile' > 'Address Book' to add or edit your delivery address.

12. What if I receive the wrong product?
→ Contact support immediately through the 'Contact Us' form. We’ll resolve it quickly.

13. Do you offer lab test bookings?
→ Yes. You can schedule diagnostic tests and enjoy home sample collection.

14. Where can I view my prescriptions?
→ All uploaded prescriptions are stored securely in 'My Prescriptions' under your profile.

15. Is my medical data safe?
→ Yes. We use end-to-end encryption to protect your health records and personal data.
""");

        faqText.setMargin(new Insets(10, 10, 10, 10));

        chatbotPanel.add(new JScrollPane(faqText), BorderLayout.CENTER);

        layeredPane.add(chatbotPanel, JLayeredPane.PALETTE_LAYER);

        // Initial positioning
        positionChatbotButton();
        positionChatbotPanel();

        // Toggle FAQ panel visibility on button click
        chatbotButton.addActionListener(e -> {
            isChatVisible = !isChatVisible;
            chatbotPanel.setVisible(isChatVisible);
            if (isChatVisible) {
                positionChatbotPanel();
            }
        });
    }

    private void positionChatbotButton() {
        int buttonWidth = 100;
        int buttonHeight = 30;

        int x = getWidth() - buttonWidth - 20;  // 20 px margin from right edge
        int y = getHeight() - buttonHeight - 40; // 40 px margin from bottom

        chatbotButton.setBounds(x, y, buttonWidth, buttonHeight);
    }

    private void positionChatbotPanel() {
        if (chatbotPanel.isVisible()) {
            int panelWidth = chatbotPanel.getWidth();
            int panelHeight = chatbotPanel.getHeight();

            int x = getWidth() - panelWidth - 20;
            int y = getHeight() - panelHeight - 100; // Slightly above button

            chatbotPanel.setBounds(x, y, panelWidth, panelHeight);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HealthTips::new);
    }
}
