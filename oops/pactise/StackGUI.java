import javax.swing.*;
import java.awt.event.*;

public class StackGUI extends JFrame implements ActionListener {

    int[] stack = new int[5];
    int top = -1;

    JTextField tf;
    JTextArea ta;
    JButton pushBtn, popBtn, displayBtn;

    StackGUI() {
        setTitle("Stack Using Array");
        setSize(400, 300);
        setLayout(null);

        tf = new JTextField();
        tf.setBounds(50, 30, 100, 30);

        pushBtn = new JButton("Push");
        pushBtn.setBounds(170, 30, 80, 30);

        popBtn = new JButton("Pop");
        popBtn.setBounds(260, 30, 80, 30);

        displayBtn = new JButton("Display");
        displayBtn.setBounds(140, 80, 100, 30);

        ta = new JTextArea();
        ta.setBounds(50, 130, 250, 100);

        add(tf);
        add(pushBtn);
        add(popBtn);
        add(displayBtn);
        add(ta);

        pushBtn.addActionListener(this);
        popBtn.addActionListener(this);
        displayBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == pushBtn) {
            if (top == stack.length - 1) {
                JOptionPane.showMessageDialog(this, "Stack Overflow");
            } else {
                int data = Integer.parseInt(tf.getText());
                stack[++top] = data;
                tf.setText("");
            }
        }

        if (e.getSource() == popBtn) {
            if (top == -1) {
                JOptionPane.showMessageDialog(this, "Stack Underflow");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Popped: " + stack[top--]);
            }
        }

        if (e.getSource() == displayBtn) {
            String s = "Stack Elements:\n";

            for (int i = top; i >= 0; i--) {
                s += stack[i] + "\n";
            }

            ta.setText(s);
        }
    }

    public static void main(String[] args) {
        new StackGUI();
    }
}