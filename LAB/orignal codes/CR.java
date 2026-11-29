import javax.swing.*;

public class CR {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Coursera Registration Portal");

        // Labels
        JLabel nameLabel = new JLabel("Name:");
        JLabel emailLabel = new JLabel("Email:");
        JLabel courseLabel = new JLabel("Course:");

        // Text Fields
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();

        // Course List
        String[] courses = {
            "Java Programming",
            "Python Programming",
            "Data Structures",
            "Machine Learning",
            "Web Development"
        };

        JComboBox<String> courseBox = new JComboBox<>(courses);

        // Register Button
        JButton registerButton = new JButton("Register");

        // Set Positions
        nameLabel.setBounds(40, 40, 100, 30);
        nameField.setBounds(140, 40, 200, 30);

        emailLabel.setBounds(40, 90, 100, 30);
        emailField.setBounds(140, 90, 200, 30);

        courseLabel.setBounds(40, 140, 100, 30);
        courseBox.setBounds(140, 140, 200, 30);

        registerButton.setBounds(140, 200, 120, 35);

        // Event Handling
        registerButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String course = (String) courseBox.getSelectedItem();

            // Validation
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Please enter your name.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (email.isEmpty()) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Please enter your email.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (!email.contains("@")) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Please enter a valid email.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Registration Details
            String details = "Registration Successful!\n\n"
                    + "Name: " + name + "\n"
                    + "Email: " + email + "\n"
                    + "Course: " + course;

            JOptionPane.showMessageDialog(
                frame,
                details,
                "Registration Details",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Add components
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(courseLabel);
        frame.add(courseBox);
        frame.add(registerButton);

        // Frame Settings
        frame.setSize(420, 320);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}