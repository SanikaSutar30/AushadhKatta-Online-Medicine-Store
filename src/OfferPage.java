import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class OfferPage extends JFrame {
    private boolean isChatVisible = false;  // Track chatbot visibility
    private JPanel chatbotPanel;
    Color deepForest = new Color(0, 51, 51);
    Font tahomaBold18 = new Font("Tahoma", Font.BOLD, 18);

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
            g.fillRect(x, y, textWidth, 3);
        }
    }

    public OfferPage() {
        setTitle("Offers - AushadhKatta");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Menu Bar
        JPanel topPanel = new JPanel(new BorderLayout());
        String[] menuItems = {
                "Buy Medicine", "Consult Doctor", "Health Tips", "Offers", "About Us", "Contact"
        };
        JPanel menuBar = new JPanel(new GridLayout(1, menuItems.length, 20, 0));

        for (String item : menuItems) {
            JButton btn;
            if (item.equals("Offers")) {
                btn = new UnderlineButton(item);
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
                if (item.equals("Health Tips")) {
                    btn.addActionListener(e -> {
                        HealthTips healthTips = new HealthTips();
                        healthTips.setVisible(true);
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

        // Create a panel to hold title and carousel vertically
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);

        // Title
        JLabel titleLabel = new JLabel("Exclusive Offers Just for You!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 600, 0, 0));
//        add(titleLabel, BorderLayout.CENTER);
        contentPanel.add(titleLabel);


// Add 30px vertical space between title and carousel
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // First Carousel Panel (3 cards)
        JPanel carouselPanel1 = new JPanel();
        carouselPanel1.setLayout(new BoxLayout(carouselPanel1, BoxLayout.X_AXIS));
        carouselPanel1.setBackground(Color.WHITE);
        carouselPanel1.setAlignmentX(Component.LEFT_ALIGNMENT);

        carouselPanel1.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel1.add(createCarouselCard("💊 20% off on Paracetamol", "📝 Valid until: 31 May", "images/ConsultDoctor1.jpg"));
        carouselPanel1.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel1.add(createCarouselCard("😷 Buy 1 Get 1 Face Masks", "📝 Limited Stock!", "images/Exercise1.jpg"));
        carouselPanel1.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel1.add(createCarouselCard("🛒 ₹100 Cashback", "📝 Min order ₹499", "images/About Us image.jpeg"));
        carouselPanel1.add(Box.createRigidArea(new Dimension(20, 0)));

// Second Carousel Panel (3 cards)
        JPanel carouselPanel2 = new JPanel();
        carouselPanel2.setLayout(new BoxLayout(carouselPanel2, BoxLayout.X_AXIS));
        carouselPanel2.setBackground(Color.WHITE);
        carouselPanel2.setAlignmentX(Component.LEFT_ALIGNMENT);

        carouselPanel2.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel2.add(createCarouselCard("🌟 Free Shipping", "📝 On orders above ₹799", "images/Exercise3.jpg"));
        carouselPanel2.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel2.add(createCarouselCard("💧 15% off on Sanitizers", "📝 While stocks last", "images/HealthTips1.jpg"));
        carouselPanel2.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel2.add(createCarouselCard("💪 Fitness Supplements", "📝 Buy 2 get 1 free", "images/HealthTips2.jpg"));
        carouselPanel2.add(Box.createRigidArea(new Dimension(20, 0)));

// Third Carousel Panel (3 cards)
        JPanel carouselPanel3 = new JPanel();
        carouselPanel3.setLayout(new BoxLayout(carouselPanel3, BoxLayout.X_AXIS));
        carouselPanel3.setBackground(Color.WHITE);
        carouselPanel3.setAlignmentX(Component.LEFT_ALIGNMENT);

        carouselPanel3.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel3.add(createCarouselCard("🍀 Herbal Remedies", "📝 10% off", "images/AddToCart.png"));
        carouselPanel3.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel3.add(createCarouselCard("💡 Health Gadgets", "📝 Special Discounts", "images/contact us image.jpg"));
        carouselPanel3.add(Box.createRigidArea(new Dimension(20, 0)));
        carouselPanel3.add(createCarouselCard("🩹 First Aid Kits", "📝 Limited Offer", "images/Exercise2.jpg"));
        carouselPanel3.add(Box.createRigidArea(new Dimension(20, 0)));

// Wrap each carousel panel inside JScrollPane (horizontal scroll)
        JScrollPane scrollPane1 = new JScrollPane(carouselPanel1,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane1.setBorder(null);
        scrollPane1.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane1.getHorizontalScrollBar().setUnitIncrement(16);

        JScrollPane scrollPane2 = new JScrollPane(carouselPanel2,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane2.setBorder(null);
        scrollPane2.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane2.getHorizontalScrollBar().setUnitIncrement(16);

        JScrollPane scrollPane3 = new JScrollPane(carouselPanel3,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane3.setBorder(null);
        scrollPane3.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane3.getHorizontalScrollBar().setUnitIncrement(16);

// Add first carousel scroll pane to content panel
        contentPanel.add(scrollPane1);

// Add vertical spacing between carousels (20px)
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

// Add second carousel scroll pane to content panel
        contentPanel.add(scrollPane2);

// Add vertical spacing between carousels (20px)
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

// Add third carousel scroll pane to content panel
        contentPanel.add(scrollPane3);

        // Add padding around the content panel
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));


// Finally add contentPanel in CENTER of the frame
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

//        add(scrollPane, BorderLayout.SOUTH);
        setVisible(true);
    }

    private JPanel createCarouselCard(String title, String validity, String imagePath) {
        RoundPanel card = new RoundPanel(25);
        card.setPreferredSize(new Dimension(280, 200));
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel imageLabel = new JLabel();
        try {
            ImageIcon icon = new ImageIcon(imagePath);
            Image scaled = icon.getImage().getScaledInstance(100, 70, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imageLabel.setText("No Image");
        }
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel validLabel = new JLabel(validity);
        validLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        validLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton buyBtn = new JButton("Buy Now");
        buyBtn.setBackground(new Color(100, 149, 237));
        buyBtn.setForeground(Color.WHITE);
        buyBtn.setFocusPainted(false);
        buyBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        buyBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        buyBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

// Add mouse listener for hover effect
        buyBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalBg = buyBtn.getBackground();
            Color hoverBg = new Color(70, 130, 180); // a lighter/darker blue for hover effect

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
//                buyBtn.setBackground(hoverBg);
                buyBtn.setForeground(Color.black);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                buyBtn.setBackground(originalBg);
                buyBtn.setForeground(Color.WHITE);
            }
        });

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(imageLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(validLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(buyBtn);

        return card;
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
        SwingUtilities.invokeLater(() -> new OfferPage());
    }
}
