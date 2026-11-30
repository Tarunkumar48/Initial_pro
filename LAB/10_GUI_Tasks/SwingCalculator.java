import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingCalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 200);
        frame.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel num1Label = new JLabel("Number 1:");
        JTextField num1Text = new JTextField();
        JLabel num2Label = new JLabel("Number 2:");
        JTextField num2Text = new JTextField();

        JButton addButton = new JButton("Add");
        JButton subButton = new JButton("Subtract");
        
        JLabel resultLabel = new JLabel("Result:");

        ActionListener calcAction = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(num1Text.getText());
                    double num2 = Double.parseDouble(num2Text.getText());
                    double result = 0;

                    if (e.getSource() == addButton) {
                        result = num1 + num2;
                    } else if (e.getSource() == subButton) {
                        result = num1 - num2;
                    }
                    resultLabel.setText("Result=" + result);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid Input");
                }
            }
        };

        addButton.addActionListener(calcAction);
        subButton.addActionListener(calcAction);

        frame.add(num1Label);
        frame.add(num1Text);
        frame.add(num2Label);
        frame.add(num2Text);
        frame.add(addButton);
        frame.add(subButton);
        frame.add(new JLabel()); // empty space
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}
