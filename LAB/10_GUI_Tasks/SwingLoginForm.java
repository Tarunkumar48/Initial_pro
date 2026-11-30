import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingLoginForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Login Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel userLabel = new JLabel("Username:");
        JTextField userText = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField();

        JButton loginButton = new JButton("Login");
        JButton resetButton = new JButton("Reset");
        
        JLabel messageLabel = new JLabel("");

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword());

                if (username.isEmpty()) {
                    messageLabel.setText("Username Required");
                } else if (password.isEmpty()) {
                    messageLabel.setText("Password Required");
                } else {
                    messageLabel.setText("Login Successful");
                }
            }
        });

        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                userText.setText("");
                passText.setText("");
                messageLabel.setText("Form Cleared Successfully");
            }
        });

        frame.add(userLabel);
        frame.add(userText);
        frame.add(passLabel);
        frame.add(passText);
        frame.add(loginButton);
        frame.add(resetButton);
        frame.add(new JLabel()); // empty space
        frame.add(messageLabel);

        frame.setVisible(true);
    }
}
