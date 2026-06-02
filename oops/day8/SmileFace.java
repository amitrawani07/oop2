import javax.swing.*;
import java.awt.*;

public class SmileFace extends JPanel {

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Face
        g.setColor(Color.yellow);
        g.fillOval(100, 80, 200, 200);

        // Eyes
        g.setColor(Color.BLACK);
        g.fillOval(150, 140, 20, 20);
        g.fillOval(230, 140, 20, 20);

        // Smile
        g.drawArc(150, 170, 100, 60, 180, 180);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Smiley Face");

        frame.add(new SmileFace());
        frame.setSize(400, 400);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}