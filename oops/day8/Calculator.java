import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField tf;

    double num1 = 0, result = 0;
    String op = "";

    Calculator() {

        setTitle("Calculator");

        tf = new JTextField();
        add(tf, BorderLayout.NORTH);

        JPanel panel = new JPanel();

        // Grid Layout
        panel.setLayout(new GridLayout(5, 4));

        String buttons[] = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0",".","=","+",
            "C"
        };

        for(String text : buttons) {

            JButton b =
                new JButton(text);

            b.addActionListener(this);

            panel.add(b);
        }

        add(panel);

        setSize(300,350);

        setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        setVisible(true);
    }

    public void actionPerformed(
        ActionEvent e
    ) {

        String cmd =
            e.getActionCommand();

        if("0123456789.".contains(cmd)) {

            tf.setText(
                tf.getText()+cmd
            );
        }

        else if("+-*/".contains(cmd)) {

            if(op.equals("")) {

                num1 =
                    Double.parseDouble(
                        tf.getText()
                    );

            } else {

                calculate();
            }

            op = cmd;

            tf.setText("");
        }

        else if(cmd.equals("=")) {

            calculate();

            op = "";
        }

        else if(cmd.equals("C")) {

            num1 = 0;

            result = 0;

            op = "";

            tf.setText("");
        }
    }

    void calculate() {

        double num2 =
            Double.parseDouble(
                tf.getText()
            );

        switch(op) {

            case "+":
                result =
                    num1 + num2;
                break;

            case "-":
                result =
                    num1 - num2;
                break;

            case "*":
                result =
                    num1 * num2;
                break;

            case "/":
                result =
                    num1 / num2;
                break;
        }

        num1 = result;

        tf.setText(
            String.valueOf(result)
        );
    }

    public static void main(
        String[] args
    ) {

        new Calculator();
    }
}