

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.*;

public class AboutPage extends JFrame {

    Color deepForest = new Color(0, 51, 51);
    Font tahomaBold18 = new Font("Tahoma", Font.BOLD, 18);

    private boolean isChatVisible = false;  // Track chatbot visibility
    private JPanel chatbotPanel;             // Chatbot panel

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

    public AboutPage() {
        setTitle("About AushadhKatta");
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Font titleFont = new Font("Tahoma", Font.BOLD, 20);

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
            if (item.equals("About Us")) {
                // Use custom UnderlineButton for "About Us"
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

        // === CONTENT PANEL ===
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        contentPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("About AushadhKatta");
        titleLabel.setFont(titleFont);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(titleLabel);

        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        contentPanel.add(createSection("Who We Are",
                "AushadhKatta is your trusted digital companion in health and wellness. " +
                        "We aim to make quality medicines and healthcare services accessible across India—" +
                        "especially in tier-2 and tier-3 cities."));

        contentPanel.add(createSection("What We Do",
                "At AushadhKatta, we provide:\n" +
                        "• Online Pharmacy with genuine medicines and healthcare essentials.\n" +
                        "• Reliable home delivery service for prescriptions and OTC products.\n" +
                        "• Easy diagnostic test bookings with home sample collection.\n" +
                        "• A digital health vault to store all your medical records securely.\n" +
                        "• Doctor consultations (Coming Soon)."));

        contentPanel.add(createSection("Why Choose Us",
                "✓ Authentic medicines from trusted suppliers.\n" +
                        "✓ Quick doorstep delivery with real-time tracking.\n" +
                        "✓ Community-first approach, serving small towns and cities.\n" +
                        "✓ User-friendly interface designed for all age groups."));

        contentPanel.add(createSection("Our Vision",
                "To be India’s most reliable and user-friendly digital health platform—" +
                        "bringing affordable care and authentic products to every doorstep."));

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(null);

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
        sectionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sectionPanel.setBackground(Color.WHITE);

        JLabel sectionTitle = new JLabel(title);
        sectionTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        sectionPanel.add(sectionTitle);

        JTextArea sectionText = new JTextArea(content);
        sectionText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        sectionText.setEditable(false);
        sectionText.setWrapStyleWord(true);
        sectionText.setLineWrap(true);
        sectionText.setOpaque(false);
        sectionText.setAlignmentX(Component.LEFT_ALIGNMENT);
        sectionText.setBorder(null);

        sectionPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        sectionPanel.add(sectionText);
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
        SwingUtilities.invokeLater(AboutPage::new);
    }
}
