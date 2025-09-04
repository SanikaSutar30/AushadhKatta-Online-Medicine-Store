
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.File;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;


public class Landing extends JFrame {
    private boolean isChatVisible = false;  // Track chatbot visibility
    private JPanel chatbotPanel;             // Chatbot panel
    Color deepForest = new Color(0, 51, 51);
    Font tahomaBold18 = new Font("Tahoma", Font.BOLD, 18);
    public Landing() {
        // Declare buttons globally for icon usage
        JButton cartButton;
        JButton loginButton;

        setTitle("AushadhKatta - Online Medicine Store");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Fonts and Colors
        Font tahomaPlain16 = new Font("Tahoma", Font.PLAIN, 16);
        Font tahomaBold18 = new Font("Tahoma", Font.BOLD, 18);
        Font tahomaBold20 = new Font("Tahoma", Font.BOLD, 20);
        Font tahomaBold30 = new Font("Tahoma", Font.BOLD, 30);

        Color forestGreen = new Color(34, 139, 34);
        Color deepForest = new Color(0x145C58);

        // --- TOP NAV PANEL ---
        JPanel topNav = new JPanel();
        topNav.setBackground(Color.WHITE);
        topNav.setLayout(new BoxLayout(topNav, BoxLayout.X_AXIS));
        topNav.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // 1) Logo
        ImageIcon rawLogo = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\MainLogo.png");
        Image logoImg = rawLogo.getImage().getScaledInstance(-1, 70, Image.SCALE_SMOOTH);
        topNav.add(new JLabel(new ImageIcon(logoImg)));
        topNav.add(Box.createRigidArea(new Dimension(20, 0)));  // Reduced from 40 to 20

        // 2) Location panel
        JPanel locPanel = new JPanel();
        locPanel.setBackground(Color.WHITE);
        locPanel.setLayout(new BoxLayout(locPanel, BoxLayout.Y_AXIS));

        ImageIcon rawLoc = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\Location.png");
        Image locImg = rawLoc.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        JLabel locationIcon = new JLabel(new ImageIcon(locImg));

        JLabel addressText = new JLabel(" Delivery Address");
        addressText.setFont(tahomaPlain16);

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row1.setOpaque(false);
        row1.add(locationIcon);
        row1.add(addressText);
        locPanel.add(row1);
        locPanel.add(Box.createVerticalStrut(5));

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row2.setOpaque(false);
        JComboBox<String> areaDropdown = new JComboBox<>(new String[]{
                "Shivaji Peth", "Rajarampuri", "Tarabai Park", "Rankala", "Udyamnagar"
        });
        areaDropdown.setFont(tahomaPlain16);
        areaDropdown.setPreferredSize(new Dimension(180, 28));
        row2.add(areaDropdown);
        locPanel.add(row2);

        topNav.add(locPanel);

        // Add glue to push search bar + button towards center
        topNav.add(Box.createHorizontalGlue());

        // 3) Round Search Panel - Custom Layout to remove internal padding
        JPanel roundedSearchPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.GRAY);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
            }
        };
        roundedSearchPanel.setOpaque(false);
        roundedSearchPanel.setPreferredSize(new Dimension(400, 36));
        roundedSearchPanel.setMaximumSize(new Dimension(400, 36));

        // Load and set search icon
        ImageIcon searchIcon = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\Search.png");
        Image scaledSearchIcon = searchIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(scaledSearchIcon));
        iconLabel.setBounds(10, 6, 24, 24); // Adjusted positioning
        roundedSearchPanel.add(iconLabel);

        // Configure text field with no internal padding
        JTextField searchInput = new JTextField("Search here your medicine");
        searchInput.setFont(new Font("Tahoma", Font.PLAIN, 14));
        searchInput.setForeground(Color.GRAY);
        searchInput.setBorder(null);
        searchInput.setOpaque(false);
        searchInput.setCaretColor(Color.BLACK);
        searchInput.setBounds(40, 5, 340, 26); // Height aligns nicely
        searchInput.setMargin(new Insets(0, 0, 0, 0)); // Remove text padding

        // Placeholder behavior
        searchInput.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (searchInput.getText().equals("Search here your medicine")) {
                    searchInput.setText("");
                    searchInput.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (searchInput.getText().isEmpty()) {
                    searchInput.setText("Search here your medicine");
                    searchInput.setForeground(Color.GRAY);
                }
            }
        });

        roundedSearchPanel.add(searchInput);

        topNav.add(roundedSearchPanel);

        // 4) Search Button
        JButton searchButton = new JButton("Search");
        searchButton.setFont(tahomaBold18);
        searchButton.setBackground(deepForest);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setPreferredSize(new Dimension(110, 32)); // Reduced size for balance

        searchButton.addActionListener(e -> {
            String query = searchInput.getText().trim();
            if (!query.equals("") && !query.equals("Search here your medicine")) {
                JOptionPane.showMessageDialog(this, "Searching for: " + query);
            }
        });


        // Reduced spacing between search bar and button from 10 to 5
        topNav.add(Box.createRigidArea(new Dimension(5, 0)));
        topNav.add(searchButton);
// Space between search and upload button
        topNav.add(Box.createRigidArea(new Dimension(10, 0)));

// Upload Prescription Button
        JButton uploadButton = new JButton("Upload Prescription");
        uploadButton.setFont(tahomaBold18);
        uploadButton.setBackground(deepForest); // Steel blue
        uploadButton.setForeground(Color.WHITE);
        uploadButton.setFocusPainted(false);
        uploadButton.setPreferredSize(new Dimension(220, 32)); // Wider for longer text
        uploadButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

// Action: Open file chooser
        uploadButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                JOptionPane.showMessageDialog(this, "Prescription uploaded: " + selectedFile.getName());
                // You can now process this file (save, preview, etc.)
            }
        });

        topNav.add(uploadButton);

        // Glue to push cart + login to the right edge
        topNav.add(Box.createHorizontalGlue());

        // 5) Cart Button - Icon Only
        ImageIcon cartIcon = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\AddToCart.png");
        Image scaledCartIcon = cartIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        cartButton = new JButton(new ImageIcon(scaledCartIcon));
        cartButton.setContentAreaFilled(false);
        cartButton.setBorderPainted(false);
        cartButton.setFocusPainted(false);
        cartButton.setPreferredSize(new Dimension(40, 40));
        cartButton.setToolTipText("View Cart");
        cartButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Cart clicked!"));
        topNav.add(Box.createRigidArea(new Dimension(20, 0)));
        topNav.add(cartButton);
        cartButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cartButton.setBorderPainted(true);
                cartButton.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
                cartButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                cartButton.setBorderPainted(false);
                cartButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });

        // 6) Login Button - Adjusted size and padding
        ImageIcon loginIcon = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\Login.png");
        Image scaledLoginIcon = loginIcon.getImage().getScaledInstance(28, 28, Image.SCALE_SMOOTH);
        loginButton = new JButton("Login", new ImageIcon(scaledLoginIcon));
        loginButton.setHorizontalTextPosition(SwingConstants.LEFT);
        loginButton.setFont(tahomaBold18);
        loginButton.setBackground(deepForest);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setMargin(new Insets(2, 2, 2, 2)); // Adjusted padding
        loginButton.setPreferredSize(new Dimension(110, 32)); // Adjusted overall size
        topNav.add(Box.createRigidArea(new Dimension(5, 0)));
        topNav.add(loginButton);

        add(topNav, BorderLayout.NORTH);

        // Wrap topNav and menuBar inside a vertical box
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(topNav);
        topPanel.add(Box.createRigidArea(new Dimension(0, 30))); // 20px space between topNav and menuBar

// --- MENU BAR ---
        // Menu items
        String[] menuItems = {
                "Buy Medicine", "Consult Doctor", "Health Tips",
                "Offers", "About Us", "Contact"
        };

        // GridLayout divides the panel into equal width columns for each button
        JPanel menuBar = new JPanel(new GridLayout(1, menuItems.length, 20, 0));

        for (String item : menuItems) {
            JButton btn;
            if (item.equals("Buy Medicine")) {
                // Use custom UnderlineButton for "About Us"
                btn = new Landing.UnderlineButton(item);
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
                if (item.equals("Offers")) {
                    btn.addActionListener(e -> {
                        OfferPage offerPage = new OfferPage();
                         offerPage.setVisible(true);
                        dispose();
                    });
                }
                if (item.equals("Consult Doctor")) {
                    btn.addActionListener(e -> {
                        DoctorPage doctorPage = new DoctorPage();
                        doctorPage.setVisible(true);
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

        topPanel.add(menuBar);



        JPanel carouselPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        carouselPanel.setPreferredSize(new Dimension(1500, 280)); // Adjust height as needed

        String[] imagePaths = {
                "E:\\MediMart\\Aushadh_Katta\\images\\image1.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image2.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image3.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image4.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image5.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image6.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image7.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image8.png",
                "E:\\MediMart\\Aushadh_Katta\\images\\image9.png"
        };

        ImageIcon[] resizedIcons = new ImageIcon[imagePaths.length];
        for (int i = 0; i < imagePaths.length; i++) {
            ImageIcon originalIcon = new ImageIcon(imagePaths[i]);
            Image scaledImg = originalIcon.getImage().getScaledInstance(350, 180, Image.SCALE_SMOOTH);
            resizedIcons[i] = new ImageIcon(scaledImg);
        }

        JPanel[] cardPanels = new JPanel[imagePaths.length];
        for (int i = 0; i < resizedIcons.length; i++) {
            JLabel imageLabel = new JLabel(resizedIcons[i]);

            RoundPanel card = new RoundPanel(30); // 30 px corner radius
            card.setPreferredSize(new Dimension(360, 190)); // slightly bigger than image
            card.setBackground(Color.WHITE);
            card.setLayout(new BorderLayout());
            card.add(imageLabel, BorderLayout.CENTER);

            cardPanels[i] = card;
        }

        final int[] currentIndex = {0};

        Timer timer = new Timer(1500, e -> {
            carouselPanel.removeAll();
            for (int i = 0; i < 4; i++) {
                int index = (currentIndex[0] + i) % cardPanels.length;
                carouselPanel.add(cardPanels[index]);
            }
            currentIndex[0] = (currentIndex[0] + 4) % cardPanels.length;
            carouselPanel.revalidate();
            carouselPanel.repaint();
        });
        timer.start();

// Load image for left side
        ImageIcon sideImageIcon = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\RightSide.jpg");
        Image scaledSideImg = sideImageIcon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
        JLabel sideImageLabel = new JLabel(new ImageIcon(scaledSideImg));

// Inside your Landing constructor, where rightContentPanel is defined

// Right content panel setup
        JPanel rightContentPanel = new JPanel();
        rightContentPanel.setLayout(new BoxLayout(rightContentPanel, BoxLayout.Y_AXIS));
        rightContentPanel.setBackground(Color.white);
        rightContentPanel.setBorder(new EmptyBorder(0, 20, 0, 0)); // padding between image and content

// Heading label aligned to left with padding inside a wrapper panel
        JLabel headingLabel = new JLabel("Buy Medicines and Essentials");
        headingLabel.setFont(new Font("Tahoma", Font.BOLD, 30));
        headingLabel.setForeground(Color.black);
        headingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

// Wrapper panel for heading with left padding 0
        JPanel headingWrapper = new JPanel();
        headingWrapper.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0)); // no gap, left aligned
        headingWrapper.setBackground(Color.white);
        headingWrapper.setBorder(new EmptyBorder(30, 0, 5, 0)); // vertical padding
        headingWrapper.add(headingLabel);
        headingWrapper.setAlignmentX(Component.LEFT_ALIGNMENT);

// Buttons panel aligned left, with no padding so buttons align exactly with heading text
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        buttonsPanel.setBackground(Color.white);
        buttonsPanel.setBorder(new EmptyBorder(0, 0, 0, 0)); // no left padding
        buttonsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton categoryButton = new JButton("\u2192  Shop by Category");
        JButton brandButton = new JButton("\u2192  Shop by Brand");
        styleButton(categoryButton);
        styleButton(brandButton);

        buttonsPanel.add(categoryButton);
        buttonsPanel.add(Box.createVerticalStrut(30));
        buttonsPanel.add(brandButton);

// Add heading and buttons to rightContentPanel
        rightContentPanel.add(headingWrapper);
        rightContentPanel.add(buttonsPanel);



// Now, create bottomPanel with horizontal layout for left image and right content
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Outer padding

// Add left image label and right content panel to bottom panel
        bottomPanel.add(sideImageLabel, BorderLayout.WEST);
        bottomPanel.add(rightContentPanel, BorderLayout.CENTER);

// Then add bottomPanel to your main layout as before
        add(bottomPanel, BorderLayout.SOUTH);



        // Now create a mainCenterPanel to hold the topPanel, carouselPanel, and bottomPanel vertically
        JPanel mainCenterPanel = new JPanel();
        mainCenterPanel.setLayout(new BoxLayout(mainCenterPanel, BoxLayout.Y_AXIS));

// Add top navigation + menu bar
        mainCenterPanel.add(topPanel);

// Optional spacing before carousel
        mainCenterPanel.add(Box.createVerticalStrut(50));

// Add carousel
        mainCenterPanel.add(carouselPanel);

// Add spacing between carousel and bottomPanel
        mainCenterPanel.add(Box.createVerticalStrut(30)); // This ensures exactly 20px

// Add bottom panel
        mainCenterPanel.add(bottomPanel);

// Add everything to the center of the frame
        add(mainCenterPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);  // Now the topPanel contains both topNav and menuBar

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

    // Inside your HomePage class (but outside any other method like constructor)
    private void styleButton(JButton button) {
        Font tahomaBold18 = new Font("Tahoma", Font.PLAIN, 25);
        Color deepForest = new Color(0x145C58);

        button.setForeground(Color.white);   // white text on deepForest bg
        button.setFont(tahomaBold18);
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);  // important to show background color
        button.setBackground(deepForest);
        button.setOpaque(true);              // must be true to see background color
        button.setBorderPainted(false);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setForeground(Color.green);  // invert colors on hover
//                button.setBackground(Color.WHITE);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setForeground(Color.white);
                button.setBackground(deepForest);
            }
        });
    }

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
        chatbotPanel.setSize(300, 180);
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
        SwingUtilities.invokeLater(Landing::new);
    }
}