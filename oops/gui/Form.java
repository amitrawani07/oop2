//package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;

public class Form {
    public static void main(String args[]){
        JFrame frame = new JFrame();
        JLabel lblname = new JLabel("name");
        JTextField txt = new JTextField(15);
        JLabel lblage = new JLabel("age");
        JTextField age = new JTextField(15);
        JButton btn = new JButton("<html>submit<br></html>");
        JLabel result = new JLabel("");

        frame.setLayout(new FlowLayout());
        frame.add(lblname);
        frame.add(txt);
        frame.add(lblage);
        frame.add(age);
        frame.add(btn);
        frame.add(result);


        frame.setSize(400,300);
        frame.setVisible(true);
        frame.setTitle("form");

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String name = txt.getText();
                result.setText("welcome " + name);
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
