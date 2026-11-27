package SimpleCalculator;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField display;
    JLabel expression;
    double num1, num2, result;
    String operator = "";

    SimpleCalculator() {
        setTitle("Simple Calculator");
        setSize(320, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

       expression = new JLabel(" ");
expression.setFont(new Font("Arial", Font.PLAIN, 16));
expression.setHorizontalAlignment(JLabel.RIGHT);

display = new JTextField();
display.setFont(new Font("Arial", Font.BOLD, 24));
display.setPreferredSize(new Dimension(300, 65));
display.setHorizontalAlignment(JTextField.RIGHT);
display.setEditable(false);

JPanel topPanel = new JPanel(new GridLayout(2, 1));
topPanel.add(expression);
topPanel.add(display);

add(topPanel, BorderLayout.NORTH);
       
        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
           panel.setPreferredSize(new Dimension(300, 280));
        String buttons[] = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {
            display.setText(display.getText() + command);
        }
        else if (command.equals("C")) {
            display.setText("");
            expression.setText(" ");
            num1 = 0;
            num2 = 0;
            operator = "";
        }
        else if (command.equals("=")) {
            try {
                num2 = Double.parseDouble(display.getText());

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if (num2 == 0) {
                            display.setText("Cannot divide by zero");
                            return;
                        }
                        result = num1 / num2;
                        break;
                    default: return;
                }

                display.setText(String.valueOf(result));
                expression.setText(num1 + " " + operator + " " + num2 + " =");
                operator = "";
            } catch (Exception ex) {
                display.setText("Error");
            }
        }
        else {
    try {
        num1 = Double.parseDouble(display.getText());
        operator = command;
        expression.setText(num1 + " " + operator);
        display.setText("");
    } catch (Exception ex) {
        display.setText("Enter a number");
    }
 }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}

