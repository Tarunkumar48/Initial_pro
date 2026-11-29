import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class code10 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Coursera Registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   //imp while building
        frame.setSize(450, 300);                 // how much should visible 
        frame.setLayout(new GridLayout(6, 2, 10, 10));

        JLabel idLabel = new JLabel("Student ID:");
        JTextField idText = new JTextField();
        
        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameText = new JTextField();
        
        JLabel courseLabel = new JLabel("Course Name:");
        JTextField courseText = new JTextField();
        
        JLabel emailLabel = new JLabel("Email ID:");
        JTextField emailText = new JTextField();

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

        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                submittedPanel.setVisible(false);
                String idStr = idText.getText();
                String name = nameText.getText();
                String course = courseText.getText();
                String email = emailText.getText();

                // Validation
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

        frame.add(idLabel);
        frame.add(idText);
        frame.add(nameLabel);
        frame.add(nameText);
        frame.add(courseLabel);
        frame.add(courseText);
        frame.add(emailLabel);
        frame.add(emailText);
        frame.add(submitButton);
        frame.add(resetButton);
        frame.add(new JLabel("")); // empty space
        frame.add(statusPanel);

        frame.setVisibletrue);
    }
}
