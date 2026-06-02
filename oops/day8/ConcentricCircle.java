import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class ConcentricCircle extends JPanel {

    int circles = 0;
    Color[] colors = new Color[10];

    public ConcentricCircle() {

        Random r = new Random();

        // Generate colors once
        for(int i=0;i<10;i++) {
            colors[i] = new Color(
                r.nextInt(256),
                r.nextInt(256),
                r.nextInt(256)
            );
        }
    }

    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        int radius = 100;

        for(int i=0;i<circles;i++) {

            g.setColor(colors[i]);

            g.drawOval(
                200-radius,
                200-radius,
                radius*2,
                radius*2
            );

            radius -= 10;
        }
    }

    public void animate() {

        for(int i=1;i<=10;i++) {

            circles = i;

            repaint();

            try {
                Thread.sleep(500);
            }
            catch(Exception e){}
        }
    }

    public static void main(String[] args) {

        JFrame frame =
            new JFrame("Concentric Circles");

        ConcentricCircle c =
            new ConcentricCircle();

        frame.add(c);

        frame.setSize(450,450);

        frame.setVisible(true);

        frame.setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        c.animate();
    }
}