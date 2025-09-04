
////any more features—like saving feedback to a database or sending an email


import javax.swing.*;
import java.awt.*;

public class FeedbackPage extends JFrame {
    Color deepForest = new Color(0, 51, 51);

    public FeedbackPage() {
        setTitle("Feedback");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);  // Absolute layout for precise control

        // Title Label
        JLabel titleLabel = new JLabel("Your Feedback");
        titleLabel.setBounds(300, 20, 400, 50);
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 36));
        add(titleLabel);

        // Image Label (placed below the title)
        ImageIcon feedbackImage = new ImageIcon("E:/MediMart/Aushadh_Katta/images/feedback image.jpg");
        Image scaledImage = feedbackImage.getImage().getScaledInstance(700, 300, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
        imageLabel.setBounds(25, 80, 850, 150);
        add(imageLabel);

        // Name Label and TextField (below image)
        JLabel nameLabel = new JLabel("Name :");
        nameLabel.setBounds(150, 250, 100, 40);
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setFont(new Font("Sans Serif", Font.BOLD, 20));
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(260, 250, 450, 40);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        nameField.setForeground(Color.BLACK);
        nameField.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 5, Color.gray));
        add(nameField);

        // Email Label and TextField
        JLabel emailLabel = new JLabel("Email :");
        emailLabel.setBounds(150, 310, 100, 40);
        emailLabel.setForeground(Color.BLACK);
        emailLabel.setFont(new Font("Sans Serif", Font.BOLD, 20));
        add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(260, 310, 450, 40);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        emailField.setForeground(Color.BLACK);
        emailField.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 5, Color.gray));
        add(emailField);

        // Feedback Label and TextArea
        JLabel feedbackLabel = new JLabel("Feedback :");
        feedbackLabel.setBounds(150, 370, 120, 40);
        feedbackLabel.setForeground(Color.BLACK);
        feedbackLabel.setFont(new Font("Sans Serif", Font.BOLD, 20));
        add(feedbackLabel);

        JTextArea feedbackArea = new JTextArea();
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        feedbackArea.setForeground(Color.BLACK);
        feedbackArea.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 5, Color.gray));
        JScrollPane scrollPane = new JScrollPane(feedbackArea);
        scrollPane.setBounds(260, 370, 450, 150);
        add(scrollPane);

        // Submit Button
        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(370, 550, 150, 45);
        submitButton.setBackground(deepForest);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(submitButton);

        // Submit action
        submitButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String feedback = feedbackArea.getText().trim();

            if (name.isEmpty() || email.isEmpty() || feedback.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int choice = JOptionPane.showOptionDialog(this,
                    "Thank you for your feedback, " + name + "!\nWhat do you want to do next?",
                    "Feedback Submitted",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    new String[]{"Go to Home Page", "Exit Application"},
                    "Go to Home Page");

            if (choice == JOptionPane.YES_OPTION) {
                this.dispose();
                new Landing(); // Replace with your landing class
            } else {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FeedbackPage().setVisible(true);
        });
    }
}
