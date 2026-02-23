package OOPinJava;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorX implements ActionListener {
    JFrame f;
    JButton addButton, minusButton, mulButton, divButton;
    JButton[] numButtons;
    JTextField r, Number1, Number2;
    boolean isFirstNumber = true;

    public CalculatorX() {
        f = new JFrame("Calculator");
        f.setLayout(new GridLayout(6, 3, 10, 10));
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        f.add(new JLabel("Number 1:"));
        Number1 = new JTextField(5);
        f.add(Number1);

        f.add(new JLabel("Number 2:"));
        Number2 = new JTextField(5);
        f.add(Number2);

        addButton = new JButton("+");
        minusButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");

        numButtons = new JButton[10];
        for (int i = 0; i <= 9; i++) {
            numButtons[i] = new JButton(String.valueOf(i));
            numButtons[i].addActionListener(this);
            f.add(numButtons[i]);
        }

        f.add(addButton);
        f.add(minusButton);
        f.add(mulButton);
        f.add(divButton);

        f.add(new JLabel("Result:"));
        r = new JTextField(20);
        r.setEditable(false);
        f.add(r);

        addButton.addActionListener(this);
        minusButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);

        Number1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                isFirstNumber = true;
            }
        });
        Number2.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                isFirstNumber = false;
            }
        });

        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i <= 9; i++) {
            if (e.getSource() == numButtons[i]) {
                if (isFirstNumber) {
                    Number1.setText(Number1.getText() + i);
                } else {
                    Number2.setText(Number2.getText() + i);
                }
                return;
            }
        }

        double n1 = Double.parseDouble(Number1.getText());
        double n2 = Double.parseDouble(Number2.getText());
        double result = 0;

        if (e.getSource() == addButton) {
            result = n1 + n2;
        } else if (e.getSource() == minusButton) {
            result = n1 - n2;
        } else if (e.getSource() == mulButton) {
            result = n1 * n2;
        } else if (e.getSource() == divButton) {
            if (n2 != 0) {
                result = n1 / n2;
            } else {
                r.setText("Syntax Error");
                return;
            }
        }

        r.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        new CalculatorX();
    }
}