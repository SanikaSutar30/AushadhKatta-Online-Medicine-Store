
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.*;
import java.util.List;

public class Doctor extends JFrame {


    private String buildTitle(String symptom, String category, String doctorName) {
        if (symptom != null && !symptom.isEmpty()) {
            return "Doctors Available for Symptom: " + symptom;
        } else if (category != null && !category.isEmpty()) {
            return "Doctors Available for Category: " + category;
        } else if (doctorName != null && !doctorName.isEmpty()) {
            return "Doctors Available for Doctor Name: " + doctorName;
        } else {
            return "Doctors Available";
        }
    }


    private String buildTitleText(String symptom, String category, String doctorName) {
        if (symptom != null && !symptom.isEmpty()) {
            return "Available Doctors for Symptom: " + symptom;
        } else if (category != null && !category.isEmpty()) {
            return "Available Doctors for Category: " + category;
        } else if (doctorName != null && !doctorName.isEmpty()) {
            return "Available Doctors for Doctor Name: " + doctorName;
        } else {
            return "Available Doctors"; // Default text if nothing searched
        }
    }

    private static final Map<String, List<DoctorInfo>> categoryDoctorMap = new HashMap<>();
    public static Map<String, List<DoctorInfo>> getCategoryDoctorMap() {
        return categoryDoctorMap;
    }

    static class DoctorInfo {
        String name;
        String specialization;
        int experience;
        String degree;
        String language;
        int fee;
        int availabilityMinutes;
        String imagePath;
       String symptoms;  // add this field

        public DoctorInfo(String name, String specialization, int experience, String degree,
                          String language, int fee, int availabilityMinutes, String imagePath, String symptoms) {
            this.name = name;
            this.specialization = specialization;
            this.experience = experience;
            this.degree = degree;
            this.language = language;
            this.fee = fee;
            this.availabilityMinutes = availabilityMinutes;
            this.imagePath = imagePath;
            this.symptoms = symptoms;
        }

        public String getName() {
            return name;
        }

        public String getSymptoms() {
            return symptoms;
        }

        public String getSpecialization() {
            return specialization;
        }
    }



    static {
        categoryDoctorMap.put("General Physician", Arrays.asList(
                new DoctorInfo("Dr Danish Khan", "General Physician", 7, "MBBS", "English, Hindi", 300, 8, "images/M1.jpg", "Fever"),
                new DoctorInfo("Dr Varshaben Patel", "General Physician", 12, "MBBS", "English, Hindi", 400, 13, "images/F1.jpg", "Cold"),
                new DoctorInfo("Dr Pujitha S N", "General Physician", 9, "MBBS, MD", "English, Hindi", 350, 10, "images/F2.jpg", "Headache"),
                new DoctorInfo("Dr Rakesh Sharma", "General Physician", 15, "MBBS, MD", "English", 500, 6, "images/M2.jpg", "Cough"),
                new DoctorInfo("Dr Neha Gupta", "General Physician", 11, "MBBS", "English, Hindi", 450, 12, "images/F3.jpg", "Fatigue")
        ));

        // Dermatologist
        categoryDoctorMap.put("Dermatologist", Arrays.asList(
                new DoctorInfo("Dr Anita Verma",         "Dermatologist",     10, "MBBS, MD",   "English",       500, 12, "images/F1.jpg", "Acne,Psoriasis"),
                new DoctorInfo("Dr Shalini Rao",         "Dermatologist",     8,  "MBBS",       "English,Hindi", 450, 15, "images/F2.jpg", "Eczema"),
                new DoctorInfo("Dr Priya Kulkarni",      "Dermatologist",     12, "MD",         "English",       550, 10, "images/F3.jpg", "Skin Rash"),
                new DoctorInfo("Dr Rahul Deshmukh",      "Dermatologist",     6,  "MBBS",       "Hindi",         400,  5, "images/M3.jpg", "Acne"),
                new DoctorInfo("Dr Maya Srinivasan",     "Dermatologist",     9,  "MBBS, MD",   "English",       600, 20, "images/F4.jpg", "Psoriasis")
        ));
        // Sexual Wellness
        categoryDoctorMap.put("Sexual Wellness", Arrays.asList(
                new DoctorInfo("Dr Anjali Mehta",         "Sexual Wellness",          11,  "MBBS",     "English,Hindi",  700, 30, "images/F5.jpg","Counseling"),
                new DoctorInfo("Dr Vikram Singh",         "Sexual Wellness",           9,  "MD",       "English",        750, 25, "images/F6.jpg","Therapy"),
                new DoctorInfo("Dr Neelam Joshi",         "Sexual Wellness",          13,  "MBBS",     "Hindi, English", 800, 20, "images/F1.jpg","ED"),
                new DoctorInfo("Dr Rohit Malhotra",       "Sexual Wellness",           8,  "MD",       "English",        650, 35, "images/M4.jpg","Infertility"),
                new DoctorInfo("Dr Priyanka Desai",       "Sexual Wellness",          10,  "MBBS",     "English,Hindi",  720, 28, "images/F2.jpg","Counseling")
        ));

        // Obstetrician-Gynecologist
        categoryDoctorMap.put("Obstetrician-Gynecologist", Arrays.asList(
                new DoctorInfo("Dr Kavita Patel",         "Obstetrician-Gynecologist",14,  "MBBS, MD", "English",        800, 25, "images/F3.jpg","Pregnancy"),
                new DoctorInfo("Dr Sunita Rao",            "Obstetrician-Gynecologist",12,  "MBBS",     "English,Hindi",  750, 30, "images/F4.jpg","Prenatal Care"),
                new DoctorInfo("Dr Meera Iyer",            "Obstetrician-Gynecologist",16,  "MBBS, DGO","English",        850, 20, "images/F5.jpg","Labor"),
                new DoctorInfo("Dr Anita Chopra",          "Obstetrician-Gynecologist",11,  "MD",       "Hindi, English", 780, 22, "images/F5.jpg","Postnatal Care"),
                new DoctorInfo("Dr Priya Menon",           "Obstetrician-Gynecologist",13,  "MBBS",     "English",        820, 18, "images/F1.jpg","Fertility")
        ));

        // Psychologist
        categoryDoctorMap.put("Psychologist", Arrays.asList(
                new DoctorInfo("Dr Rohit Kumar",          "Psychologist",             10,  "MPhil",    "English",        650, 20, "images/M1.jpg", "Stress"),
                new DoctorInfo("Dr Sonal Gupta",           "Psychologist",             12,  "PhD",      "English,Hindi",  700, 25, "images/F2.jpg", "Anxiety"),
                new DoctorInfo("Dr Arjun Shah",             "Psychologist",              8,  "MPhil",    "English",        600, 30, "images/M2.jpg", "Depression"),
                new DoctorInfo("Dr Nisha Verma",            "Psychologist",             11,  "PhD",      "Hindi, English", 720, 22, "images/F3.jpg", "PTSD"),
                new DoctorInfo("Dr Karan Desai",            "Psychologist",              9,  "MPhil",    "English",        680, 18, "images/M2.jpg", "Counseling")
        ));

        // ENT Specialist
        categoryDoctorMap.put("ENT Specialist", Arrays.asList(
                new DoctorInfo("Dr Sneha Nair",            "ENT Specialist",           12,  "MBBS, MS", "English",        750, 18, "images/F4.jpg","Ear Pain"),
                new DoctorInfo("Dr Manoj Kulkarni",        "ENT Specialist",           10,  "MBBS",     "English,Hindi",  700, 20, "images/M3.jpg","Sinusitis"),
                new DoctorInfo("Dr Pooja Singh",            "ENT Specialist",           14,  "MS",       "English",        800, 15, "images/F5.jpg","Throat Infection"),
                new DoctorInfo("Dr Vikram Rao",             "ENT Specialist",            9,  "MBBS, MS", "Hindi",          720, 25, "images/M4.jpg","Hearing Loss"),
                new DoctorInfo("Dr Anjali Deshmukh",        "ENT Specialist",           11,  "MBBS",     "English",        770, 17, "images/F6.jpg","Allergy")
        ));

        // Cardiologist
        categoryDoctorMap.put("Cardiologist", Arrays.asList(
                new DoctorInfo("Dr Amit Sharma",           "Cardiologist",             15,  "DM",       "English",        900, 30, "images/M5.jpg", "Chest Pain"),
                new DoctorInfo("Dr Rekha Kulkarni",         "Cardiologist",             13,  "MD",       "English,Hindi",  850, 25, "images/F1.jpg", "Hypertension"),
                new DoctorInfo("Dr Sanjay Verma",           "Cardiologist",             17,  "DM",       "Hindi, English", 920, 20, "images/M6.jpg", "Heart Disease"),
                new DoctorInfo("Dr Anjali Mehta",           "Cardiologist",             12,  "MD",       "English",        880, 28, "images/F2.jpg", "Arrhythmia"),
                new DoctorInfo("Dr Rakesh Gupta",           "Cardiologist",             14,  "DM",       "English,Hindi",  910, 22, "images/M7.jpg", "Angina")
        ));

        // Orthopedic
        categoryDoctorMap.put("Orthopedic", Arrays.asList(
                new DoctorInfo("Dr Priya Patel",            "Orthopedic",               11,  "MS",       "English",        800, 20, "images/F3.jpg", "Joint Pain"),
                new DoctorInfo("Dr Vishal Singh",           "Orthopedic",               13,  "MS",       "Hindi, English", 850, 18, "images/M8.jpg", "Fracture"),
                new DoctorInfo("Dr Meena Iyer",              "Orthopedic",               10,  "MBBS",     "English",        780, 25, "images/F4.jpg", "Back Pain"),
                new DoctorInfo("Dr Rajesh Kumar",            "Orthopedic",               12,  "MS",       "English,Hindi",  820, 22, "images/M1.jpg", "Arthritis"),
                new DoctorInfo("Dr Anu Desai",               "Orthopedic",               9,   "MBBS",     "English",        790, 30, "images/F5.jpg", "Sports Injury")
        ));

        // Pediatrician
        categoryDoctorMap.put("Pediatrician", Arrays.asList(
                new DoctorInfo("Dr Kavya Menon",            "Pediatrician",             10,  "MBBS, MD", "English",        700, 15, "images/F1.jpg", "Child Fever"),
                new DoctorInfo("Dr Rohit Malhotra",         "Pediatrician",              8,  "MBBS",     "English,Hindi",  650, 20, "images/M1.jpg", "Vaccination"),
                new DoctorInfo("Dr Shreya Kapoor",           "Pediatrician",             12,  "MD",       "English",        720, 18, "images/F2.jpg", "Nutrition"),
                new DoctorInfo("Dr Arjun Rao",               "Pediatrician",             11,  "MBBS",     "Hindi, English",  680, 25, "images/M3.jpg", "Growth Check"),
                new DoctorInfo("Dr Nidhi Jain",              "Pediatrician",              9,  "MBBS, MD", "English",        750, 22, "images/F1.jpg", "Developmental Milestones")
        ));
    }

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

    public Doctor(String symptom, String category, String doctorName) {

        setTitle(buildTitle(symptom, category, doctorName));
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
            if (item.equals("Consult Doctor")) {
                // Use custom UnderlineButton for "About Us"
                btn = new Doctor.UnderlineButton(item);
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

        // Create a panel below menu bar for back button
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backPanel.setBackground(Color.white);  // Match title background for seamless look
        backPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

// Back arrow button (using Unicode arrow)
        JButton backButton = new JButton("← Back");
        backButton.setFont(new Font("Tahoma", Font.PLAIN, 16));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setForeground(new Color(58, 63, 124));  // Matching your color scheme

// Add action listener to go back to DoctorPage
        backButton.addActionListener(e -> {
            DoctorPage doctorPage = new DoctorPage();
            doctorPage.setVisible(true);
            dispose();  // Close current Doctor frame
        });

// Add back button to the backPanel
        backPanel.add(backButton);


// Title label
        String titleText = buildTitleText(symptom, category, doctorName);

        JLabel title = new JLabel(titleText, SwingConstants.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 24));
        title.setBackground(Color.white);
        title.setOpaque(true);
        title.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10)); // Adjust spacing
// Wrapper to combine menu and title
        JPanel northWrapper = new JPanel();
        northWrapper.setLayout(new BorderLayout());
        northWrapper.add(topPanel, BorderLayout.NORTH);
        northWrapper.add(backPanel, BorderLayout.CENTER);  // Add back button panel below menu
        northWrapper.add(title, BorderLayout.SOUTH);
        add(northWrapper, BorderLayout.NORTH);

        List<DoctorInfo> doctors = new ArrayList<>();

        if (symptom != null && !symptom.isEmpty()) {
            for (List<DoctorInfo> docList : categoryDoctorMap.values()) {
                for (DoctorInfo doc : docList) {
                    if (doc.getSymptoms() != null && doc.getSymptoms().toLowerCase().contains(symptom.toLowerCase())) {
                        doctors.add(doc);
                        if (doctors.size() >= 5) break;
                    }
                }
                if (doctors.size() >= 5) break;
            }
        } else if (category != null && !category.isEmpty()) {
            doctors = categoryDoctorMap.getOrDefault(category, new ArrayList<>());
            // Limit to 5 doctors
            if (doctors.size() > 5) {
                doctors = doctors.subList(0, 5);
            }
        } else if (doctorName != null && !doctorName.isEmpty()) {
            for (List<DoctorInfo> docList : categoryDoctorMap.values()) {
                for (DoctorInfo doc : docList) {
                    if (doc.getName() != null && doc.getName().toLowerCase().contains(doctorName.toLowerCase())) {
                        doctors.add(doc);
                        if (doctors.size() >= 5) break;
                    }
                }
                if (doctors.size() >= 5) break;
            }
        } else {
            // Show all doctors (flattened)
            for (List<DoctorInfo> docList : categoryDoctorMap.values()) {
                doctors.addAll(docList);
                if (doctors.size() >= 5) break;
            }
            if (doctors.size() > 5) {
                doctors = doctors.subList(0, 5);
            }
        }

        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        cardPanel.setBackground(new Color(245, 245, 245));

        for (DoctorInfo doc : doctors) {
            cardPanel.add(createDoctorCard(doc));
            cardPanel.add(Box.createRigidArea(new Dimension(0, 15))); // Space between cards
        }

        JScrollPane scrollPane = new JScrollPane(cardPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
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

    private JPanel createDoctorCard(DoctorInfo doc) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(15, 0));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(800, 130));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Doctor image (placeholder)
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(100, 100));
        ImageIcon rawIcon = new ImageIcon(doc.imagePath);
        Image scaledImage = rawIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaledImage));

        // Doctor info
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);

        JLabel name = new JLabel(doc.name);
        name.setFont(new Font("Tahoma", Font.BOLD, 16));
        name.setForeground(new Color(58, 63, 124));

        JLabel spec = new JLabel(doc.specialization + " | " + doc.experience + " years exp");
        spec.setFont(new Font("Tahoma", Font.PLAIN, 14));

        JLabel degree = new JLabel(doc.degree);
        degree.setFont(new Font("Tahoma", Font.PLAIN, 14));

        JLabel speaks = new JLabel("Speaks: " + doc.language);
        speaks.setFont(new Font("Tahoma", Font.PLAIN, 13));
        speaks.setForeground(Color.DARK_GRAY);

        infoPanel.add(name);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 3)));
        infoPanel.add(spec);
        infoPanel.add(degree);
        infoPanel.add(speaks);

        // Right panel with availability and button
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setAlignmentY(Component.TOP_ALIGNMENT);

        JLabel avail = new JLabel("Available in " + doc.availabilityMinutes + " min");
        avail.setFont(new Font("Tahoma", Font.PLAIN, 14));
        avail.setForeground(new Color(0, 128, 0));

        JButton consultButton = new JButton("Consult");
        consultButton.setBackground(new Color(111, 83, 214));
        consultButton.setForeground(Color.WHITE);
        consultButton.setFocusPainted(false);
        consultButton.setFont(new Font("Tahoma", Font.BOLD, 14));
        consultButton.setAlignmentX(Component.CENTER_ALIGNMENT);


        consultButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {

                consultButton.setForeground(Color.black);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                consultButton.setForeground(Color.white);
            }
        });

        consultButton.addActionListener(e -> {
            String dName = doc.getName();
            String dSpecialization = doc.getSpecialization();

            ConsultationPage consultationPage = new ConsultationPage(dName, dSpecialization);
            consultationPage.setVisible(true);
        });



        rightPanel.add(avail);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        rightPanel.add(consultButton);

        card.add(imageLabel, BorderLayout.WEST);
        card.add(infoPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);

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
        SwingUtilities.invokeLater(() -> new Doctor("", "General Physician", ""));
    }


}
