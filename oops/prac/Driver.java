//package prac;
import java.io.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import studentpkg.Student;

class BarChat extends JPanel{
     int m = 0,p =0,c =0;
     public void setMarks(int m,int p,int c){
        this.m = m;
        this.p = p;
        this.c = c;
        repaint();
     }

    public void paintComponent(Graphics g){
        super.paintComponent(g);


        g.drawLine(50, 50, 50, 250);
        g.drawLine(50,250,370,250);

        g.setColor(Color.blue);
        g.fillRect(70, 250 - (m * 2), 50, m * 2);
        g.drawString("Math",75,270);

        g.setColor(Color.cyan);
        g.fillRect(160, 250 - (p * 2), 50, p * 2);;
        g.drawString("physics",170,270);

         g.setColor(Color.red);
        g.fillRect(250, 250 - (c * 2), 50, c * 2);
        g.drawString("chemistry",255,270);
    }
}

public class Driver {
    public static void main(String[] args) {

         JFrame frame = new JFrame();
        frame.setSize(400,500);
        frame.setVisible(true);
        frame.setTitle("student form");
        frame.setLayout(new FlowLayout());

        JLabel sname = new JLabel("enter name");
        JTextField tname = new JTextField(15);

        JLabel sroll = new JLabel("enter roll");
        JTextField troll = new JTextField(15);

        JLabel smaths = new JLabel("maths marks");
        JTextField tmath = new JTextField(15);

        JLabel sphysics = new JLabel("physics marks");
        JTextField tphysics = new JTextField(15);

        JLabel schemistry = new JLabel("chemistry marks");
        JTextField tchemistry = new JTextField(15);

        JButton btn = new JButton("submit");

        frame.add(sname);
        frame.add(tname);
        frame.add(sroll);
        frame.add(troll);
        frame.add(smaths);
        frame.add(tmath);
        frame.add(sphysics);
        frame.add(tphysics);
        frame.add(schemistry);
        frame.add(tchemistry);
        frame.add(btn);

        BarChat b = new BarChat();
        b.setPreferredSize(new Dimension(350,300));
        frame.add(b);

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                int roll = Integer.parseInt(troll.getText());
                String name = tname.getText();
                int maths = Integer.parseInt(tmath.getText());
                int chemistry = Integer.parseInt(tchemistry.getText());
                int physics = Integer.parseInt(tphysics.getText());

                Student s = new Student(roll, name, maths, physics, chemistry);

               // BarChat b = new BarChat();
                b.setMarks(maths, physics, chemistry);

                frame.add(b);

                String str = s.showData();
                File file = new File("st.txt");
                try{
                    file.createNewFile();
                }catch(IOException ex){
                    System.out.println("msg : "+ex.getMessage());
                }

                try{
                    FileWriter filewriter = new FileWriter("st.txt");
                    filewriter.write(str);
                    filewriter.close();
                }catch(IOException ex){
                    System.out.println("msg : "+ex.getMessage());
                }
            }
        });



        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
}
