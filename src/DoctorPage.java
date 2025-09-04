
import javax.print.Doc;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Arrays;
import java.util.Map;


public class DoctorPage extends JFrame {



//    private List<Doctor> doctors = Arrays.asList(
//            new Doctor("Dr. Smith", "Cardiologist", Arrays.asList("Chest Pain", "Fatigue")),
//            new Doctor("Dr. Jane", "Neurologist", Arrays.asList("Headache", "Dizziness")),
//            new Doctor("Dr. Kumar", "General Physician", Arrays.asList("Fever", "Cold", "Cough"))
//    );


    Color deepForest = new Color(0, 51, 51);
    Font tahomaBold18 = new Font("Tahoma", Font.BOLD, 18);

    private boolean isChatVisible = false;  // Track chatbot visibility
    private JPanel chatbotPanel;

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

    public DoctorPage() {


        setTitle("Consult Doctor Through AushadhKatta");
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        setLocationRelativeTo(null);  // Center the window
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());  // Added to position top panel correctly

        Font titleFont = new Font("Tahoma", Font.BOLD, 20);
        Font sectionFont = new Font("Tahoma", Font.BOLD, 16);
        Font textFont = new Font("Tahoma", Font.PLAIN, 14);

//        Font titleFont = new Font("Tahoma", Font.BOLD, 20);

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
            if (item.equals("Consult Doctor")) {
                // Use custom UnderlineButton for "About Us"
                btn = new DoctorPage.UnderlineButton(item);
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
                if (item.equals("About Us")) {
                    btn.addActionListener(e -> {
                        AboutPage aboutPage = new AboutPage();
                        aboutPage.setVisible(true);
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

// === HEADING AND SUBHEADING PANEL ===
        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 0, 10)); // Top 20px, side padding

// Heading Line - Centered
        JLabel headingLabel = new JLabel("👨‍⚕️ Consult Doctors Through AushadhKatta", SwingConstants.CENTER);
        headingLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
        headingLabel.setForeground(deepForest);
        headingLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        headingPanel.add(headingLabel);

// STRICT 20px spacing
        headingPanel.add(Box.createRigidArea(new Dimension(0, 20)));

// Subheading Line - Left aligned with 10px left padding
        JLabel subheadingLabel = new JLabel("Select Specialist");
        subheadingLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        subheadingLabel.setForeground(Color.BLACK);
        subheadingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        subheadingLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0)); // Only 10px left padding
        headingPanel.add(subheadingLabel);

        add(headingPanel, BorderLayout.CENTER);

// === SEARCH PANEL + SYMPTOMS ===
        JPanel searchRowPanel = new JPanel();
        searchRowPanel.setLayout(new BoxLayout(searchRowPanel, BoxLayout.X_AXIS));
        searchRowPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 0, 10)); // 20px above, 10px horizontal padding
        searchRowPanel.setOpaque(false); // Transparent background

// 1. Rounded Search Panel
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

// Search icon
        ImageIcon searchIcon = new ImageIcon("E:\\MediMart\\Aushadh_Katta\\images\\Search.png");
        Image scaledSearchIcon = searchIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(scaledSearchIcon));
        iconLabel.setBounds(10, 6, 24, 24);
        roundedSearchPanel.add(iconLabel);

// Search input
        JTextField searchInput = new JTextField("Search by doctor name, specialization or symptoms");
        searchInput.setFont(new Font("Tahoma", Font.PLAIN, 14));
        searchInput.setForeground(Color.GRAY);
        searchInput.setBorder(null);
        searchInput.setOpaque(false);
        searchInput.setCaretColor(Color.BLACK);
        searchInput.setBounds(40, 5, 340, 26);
        searchInput.setMargin(new Insets(0, 0, 0, 0));

        searchInput.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (searchInput.getText().equals("Search by doctor name, specialization or symptoms")) {
                    searchInput.setText("");
                    searchInput.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (searchInput.getText().isEmpty()) {
                    searchInput.setText("Search by doctor name, specialization or symptoms");
                    searchInput.setForeground(Color.GRAY);
                }
            }
        });

        roundedSearchPanel.add(searchInput);

// Add search panel to row
        searchRowPanel.add(roundedSearchPanel);

// Small space
        searchRowPanel.add(Box.createRigidArea(new Dimension(5, 0)));

// 2. Search Button
        JButton searchButton = new JButton("Search");
        searchButton.setFont(tahomaBold18);
        searchButton.setBackground(deepForest);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setPreferredSize(new Dimension(110, 32));

        searchButton.addActionListener(e -> {
            String query = searchInput.getText().trim();

            if (query.isEmpty() || query.equals("Search by symptoms")) {
                JOptionPane.showMessageDialog(this, "Please enter a search term.");
                return;
            }

            boolean found = false;
            String matchedSymptom = null;
            String matchedCategory = null;
            String matchedDoctorName = null;

            Map<String, List<Doctor.DoctorInfo>> categoryDoctorMap = Doctor.getCategoryDoctorMap();

            outer:
            for (Map.Entry<String, List<Doctor.DoctorInfo>> entry : categoryDoctorMap.entrySet()) {
                String category = entry.getKey();
                List<Doctor.DoctorInfo> doctors = entry.getValue();

                for (Doctor.DoctorInfo doc : doctors) {
                    if (doc.getName().equalsIgnoreCase(query)) {
                        matchedDoctorName = doc.getName();
                        matchedCategory = doc.getSpecialization(); // optional
                        found = true;
                        break outer;
                    } else if (doc.getSpecialization().equalsIgnoreCase(query)) {
                        matchedCategory = doc.getSpecialization();
                        found = true;
                        break outer;
                    } else if (doc.getSymptoms() != null && doc.getSymptoms().toLowerCase().contains(query.toLowerCase())) {
                        matchedSymptom = query;
                        matchedCategory = doc.getSpecialization(); // optional
                        found = true;
                        break outer;
                    }
                }
            }


            if (found) {
                final String finalSymptom = matchedSymptom;
                final String finalCategory = matchedCategory;
                final String finalDoctorName = matchedDoctorName;

                SwingUtilities.invokeLater(() -> new Doctor(finalSymptom, finalCategory, finalDoctorName));
            } else {
                JOptionPane.showMessageDialog(this, "No doctor found matching the query.");
            }

        });


        searchRowPanel.add(searchButton);

// Space before symptom buttons
        searchRowPanel.add(Box.createRigidArea(new Dimension(15, 0)));

// 3. Symptom Buttons
        String[] symptoms = {"Fever", "Cold", "Headache", "Cough", "Stomach Pain", "Fatigue", "Allergy", "Vomiting", "Sore Throat"};
        for (String symptom : symptoms) {
            JButton symptomBtn = new JButton(symptom);
            symptomBtn.setFont(new Font("Tahoma", Font.PLAIN, 13));
            symptomBtn.setBackground(new Color(230, 230, 250)); // Soft lavender
            symptomBtn.setFocusPainted(false);
            symptomBtn.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            symptomBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            symptomBtn.setPreferredSize(new Dimension(90, 30));
            symptomBtn.setMaximumSize(new Dimension(90, 30));
            symptomBtn.setMargin(new Insets(2, 10, 2, 10));


            //  ADD THIS: When the symptom button is clicked, set text in search bar
            symptomBtn.addActionListener(e -> {
                searchInput.setText(symptom);             // Set the text
                searchInput.setForeground(Color.BLACK);   // Ensure it looks active
                searchInput.requestFocusInWindow();       // Optionally focus the input field
            });


            // Add a bit of spacing between buttons
            searchRowPanel.add(symptomBtn);
            searchRowPanel.add(Box.createRigidArea(new Dimension(5, 0)));
        }

// Finally, add searchRowPanel to headingPanel
        headingPanel.add(searchRowPanel);

        JPanel categoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        categoryPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        categoryPanel.setBackground(Color.WHITE);

        String[][] categories = {

                {"60% OFF", "General Physician", "Common health issues", "₹199", "₹499", "Available in 8 min"},
                {"75% OFF", "Dermatologist", "Skin and Hair related issues", "₹199", "₹799", "Available in 8 min"},
                {"75% OFF", "Sexual Wellness", "Sexual Health related...", "₹199", "₹799", "Available Today, 4:00 PM"},
                {"75% OFF", "Obstetrician-Gynecologist", "Women health issues", "₹199", "₹799", "Available in 10 min"},
                {"70% OFF", "Psychologist", "Mental wellness", "₹250", "₹850", "Available Today, 2:00 PM"},
                {"65% OFF", "ENT Specialist", "Ear, nose, and throat", "₹350", "₹999", "Available Tomorrow, 11 AM"},
                // NEW ENTRIES
                {"50% OFF", "Cardiologist", "Heart-related issues", "₹499", "₹999", "Available Today, 5:00 PM"},
                {"55% OFF", "Orthopedic", "Bone and joint problems", "₹399", "₹899", "Available Tomorrow, 9 AM"},
                {"60% OFF", "Pediatrician", "Child health care", "₹299", "₹699", "Available Today, 3:00 PM"}
        };

        for (String[] cat : categories) {

            String categoryTitle = cat[1];
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(new Color(245, 245, 255));
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(180, 180, 220)),
                    BorderFactory.createEmptyBorder(6, 8, 6, 8)
            ));
            card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            card.setMaximumSize(new Dimension(150, 50)); // Size control
            card.setPreferredSize(new Dimension(300, 130));

            card.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    searchInput.setText(categoryTitle);
                    searchInput.setForeground(Color.BLACK);
                    searchInput.requestFocusInWindow();
                    searchButton.doClick();
                }

                public void mouseEntered(MouseEvent e) {
                    card.setBackground(new Color(225, 225, 245));
                }

                public void mouseExited(MouseEvent e) {
                    card.setBackground(new Color(245, 245, 255));
                }
            });

            JLabel discount = new JLabel(cat[0]);
            discount.setForeground(Color.WHITE);
            discount.setBackground(new Color(100, 0, 200));
            discount.setOpaque(true);
            discount.setFont(new Font("Tahoma", Font.BOLD, 11));
            discount.setAlignmentX(Component.LEFT_ALIGNMENT);
            discount.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));

            JLabel title = new JLabel(categoryTitle);
            title.setFont(new Font("Tahoma", Font.BOLD, 15));
            title.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel desc = new JLabel("<html><div style='width:140px'>" + cat[2] + "</div></html>");
            desc.setFont(new Font("Tahoma", Font.PLAIN, 14));
            desc.setForeground(Color.DARK_GRAY);
            desc.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel price = new JLabel("<html><b>" + cat[3] + "</b> <strike style='color:gray;'>" + cat[4] + "</strike></html>");
            price.setFont(new Font("Tahoma", Font.PLAIN, 13));
            price.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel timing = new JLabel(cat[5]);
            timing.setFont(new Font("Tahoma", Font.PLAIN, 12));
            timing.setForeground(new Color(0, 130, 0));
            timing.setAlignmentX(Component.LEFT_ALIGNMENT);

            card.add(discount);
            card.add(Box.createVerticalStrut(4));
            card.add(title);
            card.add(Box.createVerticalStrut(4));

            card.add(desc);
            card.add(Box.createVerticalStrut(4));

            card.add(price);
            card.add(Box.createVerticalStrut(4));

            card.add(timing);
            card.add(Box.createVerticalStrut(4));

            categoryPanel.add(card);
        }



// Add to main container
        headingPanel.add(Box.createVerticalStrut(10));
        headingPanel.add(categoryPanel);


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
        new DoctorPage();
    }
}
