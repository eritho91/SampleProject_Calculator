package se.iths.erikthorell.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Launch {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GUI::new);
    }
}

class GUI implements ActionListener {
    private final JTextField display = new JTextField();

    private String input = "";
    private double num1 = 0, num2 = 0;
    private String operator = "";

    GUI() {
        JFrame frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.setLayout(new BorderLayout(10, 10));
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(this);
            panel.add(btn);
        }
        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = ((JButton)e.getSource()).getText();

        if (cmd.equals("C")) {
            input = "";
            operator = "";
            num1 = num2 = 0;
            display.setText("");
            return;
        }

        if ("+-*/".contains(cmd)) {
            try {
                num1 = Double.parseDouble(input);
                operator = cmd;
                input = "";
                // visa num1 utan ".0" om det är ett heltal
                if (num1 == (long) num1)
                    display.setText((long) num1 + " " + operator + " ");
                else
                    display.setText(num1 + " " + operator + " ");
            } catch (Exception ex) {
                display.setText("Error");
                input = "";
            }
            return;
        }

        if (cmd.equals("=")) {
            try {
                num2 = Double.parseDouble(input);
                double result = switch (operator) {
                    case "+" -> num1 + num2;
                    case "-" -> num1 - num2;
                    case "*" -> num1 * num2;
                    case "/" -> num2 == 0 ? Double.NaN : num1 / num2;
                    default -> num2;
                };
                // visa utan .0 om resultatet är heltal
                if (result == (long) result)
                    display.setText(String.valueOf((long) result));
                else
                    display.setText(String.valueOf(result));
                input = display.getText();
            } catch (Exception ex) {
                display.setText("Error");
                input = "";
            }
            return;
        }

        // annars: siffror eller punkt
        input += cmd;
        display.setText(display.getText() + cmd);
    }
}
