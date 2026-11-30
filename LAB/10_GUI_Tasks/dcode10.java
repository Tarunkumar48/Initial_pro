import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class dcode10 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Coursera Registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 340);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel idLabel = new JLabel("Student ID:");
        JTextField idText = new JTextField();
        idText.setBackground(new Color(139, 0, 0));
        idText.setForeground(Color.WHITE);

        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameText = new JTextField();
        nameText.setBackground(new Color(255, 249, 196));

        JLabel courseLabel = new JLabel("Course Name:");
        JTextField courseText = new JTextField();
        courseText.setBackground(new Color(45, 45, 45));
        courseText.setForeground(Color.WHITE);

        JLabel emailLabel = new JLabel("Email ID:");
        JTextField emailText = new JTextField();
        emailText.setBackground(new Color(187, 222, 251));

        JButton submitButton = new JButton("Submit");
        JButton resetButton = new JButton("Reset");

        submitButton.setBackground(new Color(46, 125, 50));
        submitButton.setForeground(Color.WHITE);
        resetButton.setBackground(new Color(25, 118, 210));
        resetButton.setForeground(Color.WHITE);

        JLabel messageLabel = new JLabel("");
        JLabel submittedLabel = new JLabel("Submitted Successfully");
        JPanel submittedPanel = new JPanel();
        submittedPanel.setBackground(new Color(220, 237, 200));
        submittedLabel.setForeground(new Color(46, 125, 50));
        submittedPanel.add(submittedLabel);
        submittedPanel.setVisible(false);

        JPanel statusPanel = new JPanel(new GridLayout(2, 1));
        statusPanel.add(messageLabel);
        statusPanel.add(submittedPanel);

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(25, 58, 99));
        JLabel titleLabel = new JLabel("Manu's Coursera Registration Form");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                submittedPanel.setVisible(false);
                String idStr = idText.getText();
                String name = nameText.getText();
                String course = courseText.getText();
                String email = emailText.getText();

                if (name.trim().isEmpty()) {
                    messageLabel.setText("Student Name Required");
                    return;
                }

                if (course.trim().isEmpty()) {
                    messageLabel.setText("Course Name Required");
                    return;
                }

                if (!email.contains("@")) {
                    messageLabel.setText("Invalid Email Address");
                    return;
                }

                try {
                    int studentId = Integer.parseInt(idStr);
                    if (studentId <= 0) {
                        messageLabel.setText("Student ID must be positive");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    messageLabel.setText("Invalid Student ID");
                    return;
                }

                messageLabel.setText("");
                submittedPanel.setVisible(true);
            }
        });

        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                idText.setText("");
                nameText.setText("");
                courseText.setText("");
                emailText.setText("");
                messageLabel.setText("Form Cleared Successfully");
                submittedPanel.setVisible(false);
            }
        });

        formPanel.add(idLabel);
        formPanel.add(idText);
        formPanel.add(nameLabel);
        formPanel.add(nameText);
        formPanel.add(courseLabel);
        formPanel.add(courseText);
        formPanel.add(emailLabel);
        formPanel.add(emailText);
        formPanel.add(submitButton);
        formPanel.add(resetButton);
        formPanel.add(new JLabel(""));
        formPanel.add(statusPanel);

        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(formPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
