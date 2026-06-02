//
import java.awt.*;
import javax.swing.*;

public class FirstSwing{
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(500,300) ;
        frame.setLayout(new GridLayout(2,2));

        frame.add(new JButton("btn1"));
        frame.add(new JButton("btn2"));
        frame.add(new JButton("btn3"));
        frame.add(new JButton("btn4"));

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}