
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;

public class ContactPage extends JFrame {
    private boolean isChatVisible = false;  // Track chatbot visibility
    private JPanel chatbotPanel;

    Color deepForest = new Color(0, 51, 51);
    Font tahomaBold18 = new Font("Tahoma", Font.BOLD, 18);

    // Custom JButton subclass that draws a continuous underline below the text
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

            // Center text horizontally
            int x = (getWidth() - textWidth) / 2;

            // y position just below baseline + 2 pixels
            int y = (getHeight() + fm.getAscent()) / 2 + 2;

            g.setColor(underlineColor);

            // Draw a thicker underline - height 3 pixels
            int underlineHeight = 3;
            g.fillRect(x, y, textWidth, underlineHeight);
        }

    }
    public ContactPage() {
        setTitle("Contact Us - AushadhKatta");
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout()); // Ensure top and center regions

        Font titleFont = new Font("Tahoma", Font.BOLD, 20);
        Font sectionFont = new Font("Tahoma", Font.BOLD, 16);
        Font textFont = new Font("Tahoma", Font.PLAIN, 14);

        // === TOP PANEL WITH MENU BAR THAT TAKES FULL WIDTH ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));  // padding around

        // Menu items
        String[] menuItems = {
                "Buy Medicine", "Consult Doctor", "Health Tips",
                "Offers", "About Us", "Contact"
        };

        // GridLayout divides the panel into equal width columns for each button
        JPanel menuBar = new JPanel(new GridLayout(1, menuItems.length, 20, 0));

        for (String item : menuItems) {
            JButton btn;
            if (item.equals("Contact")) {
                // Use custom UnderlineButton for "About Us"
                btn = new ContactPage.UnderlineButton(item);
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
                    // Already on About Us page; no action
                });

            } else {
                btn = new JButton(item);
                btn.setForeground(Color.BLACK);
                btn.setFont(tahomaBold18);
                btn.setFocusPainted(false);

                // Transparent buttons - no background or border
                btn.setContentAreaFilled(false);
                btn.setOpaque(false);
                btn.setBorderPainted(false);

                // Hover effect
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
                if (item.equals("Health Tips")) {
                    btn.addActionListener(e -> {
                        HealthTips healthTips = new HealthTips();
                         healthTips.setVisible(true);
                        dispose();
                    });
                }
                if (item.equals("Offers")) {
                    btn.addActionListener(e -> {
                        OfferPage offerPage = new OfferPage();
                         offerPage.setVisible(true);dispose();
                    });
                }
                if (item.equals("Consult Doctor")) {
                    btn.addActionListener(e -> {
//                        DoctorPage doctorPage = new DoctorPage();
//                        doctorPage.setVisible(true);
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
            }
            menuBar.add(btn);
        }

        topPanel.add(menuBar, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // === MAIN CONTENT ===
        JPanel verticalContent = new JPanel();
        verticalContent.setLayout(new BoxLayout(verticalContent, BoxLayout.Y_AXIS));
        verticalContent.setBackground(Color.WHITE);

        // Title
        JLabel titleLabel = new JLabel("Contact Us for Enquiries / Support");
        titleLabel.setFont(titleFont);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        verticalContent.add(Box.createVerticalStrut(10));
        verticalContent.add(titleLabel);
        verticalContent.add(Box.createVerticalStrut(20));

        // Image
        ImageIcon icon = new ImageIcon("E:/MediMart/Aushadh_Katta/images/contact us image.jpg");
        Image scaledImage = icon.getImage().getScaledInstance(600, 300, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        verticalContent.add(imageLabel);
        verticalContent.add(Box.createVerticalStrut(20));

        // Centered wrapper for left-aligned content
        JPanel contentWrapper = new JPanel();
        contentWrapper.setLayout(new BoxLayout(contentWrapper, BoxLayout.X_AXIS));
        contentWrapper.setBackground(Color.WHITE);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setMaximumSize(new Dimension(800, Integer.MAX_VALUE));

        contentPanel.add(createSection("\n📍 AushadhKatta Pvt. Ltd.",
                "45, Medical Plaza, Station Road, Kolhapur, Maharashtra - 416001"));
        contentPanel.add(Box.createVerticalStrut(25));

        contentPanel.add(createSection("\n📞 Customer Support",
                "For any assistance regarding orders, deliveries, or product information:\n" +
                        "\n📧 support@aushadhkatta.com\n" +
                        "\n📞 +91-231-4567890 (Mon–Sat, 9 AM – 6 PM)"));
        contentPanel.add(Box.createVerticalStrut(25));

        contentPanel.add(createSection("\n🤝 Corporate & Business Inquiries",
                "\nFor partnership opportunities, supplier information, or bulk orders:\n" +
                        "\t📧 business@aushadhkatta.com\n" +
                        "\t📞 +91-231-4567891"));
        contentPanel.add(Box.createVerticalStrut(25));

        contentPanel.add(createSection("📢 Grievance Redressal",
                "If you have any complaints or unresolved issues, please contact:"));
        contentPanel.add(Box.createVerticalStrut(10));

        contentPanel.add(createSection("• Order Issues: Priya Deshpande",
                "📧 grievance.orders@aushadhkatta.com\n" +
                        "📞 +91-231-4567892"));
        contentPanel.add(Box.createVerticalStrut(10));

        contentPanel.add(createSection("• Product Quality: Rahul Patil",
                "📧 grievance.quality@aushadhkatta.com\n" +
                        "📞 +91-231-4567893"));
        contentPanel.add(Box.createVerticalStrut(10));

        contentPanel.add(createSection("• Delivery Concerns: Anjali Kulkarni",
                "📧 grievance.delivery@aushadhkatta.com\n" +
                        "📞 +91-231-4567894"));
        contentPanel.add(Box.createVerticalStrut(25));


        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // top, left, bottom, right

        JLabel note = new JLabel("<html><i>Note: Our customer care lines are open from Monday to Saturday, 9:00 AM to 6:00 PM.</i></html>");
        note.setFont(textFont);
        note.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(note);

        JButton feedbackButton = new JButton("Give Feedback");
        feedbackButton.setFont(textFont);
        feedbackButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        feedbackButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        feedbackButton.addActionListener(e -> {
            FeedbackPage feedbackPage = new FeedbackPage(); // Make this new class
            feedbackPage.setVisible(true);
        });

        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(feedbackButton);

        contentWrapper.add(Box.createHorizontalGlue());
        contentWrapper.add(contentPanel);
        contentWrapper.add(Box.createHorizontalGlue());

        verticalContent.add(contentWrapper);

        JScrollPane scrollPane = new JScrollPane(verticalContent);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setPreferredSize(getToolkit().getScreenSize());
        add(scrollPane, BorderLayout.CENTER);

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

    private JPanel createSection(String title, String content) {
        JPanel sectionPanel = new JPanel();
        sectionPanel.setLayout(new BoxLayout(sectionPanel, BoxLayout.Y_AXIS));
        sectionPanel.setBackground(Color.WHITE);
        sectionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sectionTitle = new JLabel(title);
        sectionTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        sectionPanel.add(sectionTitle);
        sectionPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0)); // left indent

        String[] lines = content.split("\n");
        for (String line : lines) {
            JLabel lineLabel;
            if (line.contains("@")) {
                String email = line.trim().replace("📧 ", "");
                lineLabel = new JLabel("<html><a href=''>" + email + "</a></html>");
                lineLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                lineLabel.setForeground(Color.BLUE);
                lineLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
                lineLabel.addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {
                        try {
                            Desktop.getDesktop().mail(new URI("mailto:" + email));
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                });
            } else {
                lineLabel = new JLabel(line);
                lineLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
            }
            lineLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            sectionPanel.add(lineLabel);
        }

        sectionPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        return sectionPanel;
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
        SwingUtilities.invokeLater(ContactPage::new);
    }
}
