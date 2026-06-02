//package gui;
import javax.swing.*;
import java.awt.*;

class MyPanel extends JPanel{
        public void paintComponent(Graphics g){
            super.paintComponent(g);
         g.setColor(Color.RED);
    g.drawRect(20,20,100,60);     // Rectangle is red

    g.setColor(Color.BLUE);
    g.drawRect(150,20,80,80);     // Square is blue

    g.setColor(Color.GREEN);
    g.drawOval(270,20,80,80);     // Circle is green

    g.setColor(Color.ORANGE);
    
    int x[] = {420,370,470};
    int y[] = {20,120,120};
    g.drawPolygon(x,y,3);
 }
}

public class Shape { 
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        
        MyPanel panel = new MyPanel();
        frame.add(panel);
        
        frame.setSize(400,300);
        frame.setVisible(true);
        frame.setTitle("shapes");
    

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
