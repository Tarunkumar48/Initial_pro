import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingRegistrationForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Registration Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameText = new JTextField();
        JLabel ageLabel = new JLabel("Age:");
        JTextField ageText = new JTextField();
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailText = new JTextField();

        JButton submitButton = new JButton("Submit");
        JLabel messageLabel = new JLabel("");

        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameText.getText();
                String ageStr = ageText.getText();
                String email = emailText.getText();

                if (name.isEmpty()) {
                    messageLabel.setText("Name Required");
                    return;
                }

                int age;
                try {
                    age = Integer.parseInt(ageStr);
                    if (age < 18 || age > 60) {
                        messageLabel.setText("Age must be between 18-60");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    messageLabel.setText("Invalid Age");
                    return;
                }

                if (!email.contains("@")) {
                    messageLabel.setText("Invalid Email");
                    return;
                }

                messageLabel.setText("Registration Successful");
            }
        });

        frame.add(nameLabel);
        frame.add(nameText);
        frame.add(ageLabel);
        frame.add(ageText);
        frame.add(emailLabel);
        frame.add(emailText);
        frame.add(submitButton);
        frame.add(messageLabel);

        frame.setVisible(true);
    }
}
