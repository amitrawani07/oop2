import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class BarChart extends JPanel {
    int maths = 0, physics = 0, chemistry = 0;

    public void setMarks(int m, int p, int c) {
        maths = m;
        physics = p;
        chemistry = c;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawLine(50, 250, 350, 250); // X-axis
        g.drawLine(50, 50, 50, 250);   // Y-axis

        g.setColor(Color.RED);
        g.fillRect(80, 250 - maths , 50, maths );
        g.drawString("Maths", 85, 270);

        g.setColor(Color.BLUE);
        g.fillRect(160, 250 - physics , 50, physics );
        g.drawString("Physics", 160, 270);

        g.setColor(Color.GREEN);
        g.fillRect(240, 250 - chemistry , 50, chemistry );
        g.drawString("Chemistry", 235, 270);
    }
}

public class MarksBarChart extends JFrame implements ActionListener {

    JTextField t1, t2, t3;
    JButton btn;
    BarChart chart;

    MarksBarChart() {
        setTitle("Marks Bar Chart");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Maths:"));
        t1 = new JTextField(5);
        add(t1);

        add(new JLabel("Physics:"));
        t2 = new JTextField(5);
        add(t2);

        add(new JLabel("Chemistry:"));
        t3 = new JTextField(5);
        add(t3);

        btn = new JButton("Show Chart");
        btn.addActionListener(this);
        add(btn);

        chart = new BarChart();
        chart.setPreferredSize(new Dimension(400, 300));
        add(chart);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int m = Integer.parseInt(t1.getText());
        int p = Integer.parseInt(t2.getText());
        int c = Integer.parseInt(t3.getText());

        chart.setMarks(m, p, c);
    }

    public static void main(String[] args) {
        new MarksBarChart();
    }
}