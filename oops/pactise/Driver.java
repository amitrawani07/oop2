import java.util.*;
import javax.swing.JOptionPane;

class Box{
    private double width;
    private double height;
    private double length;

    Box(){
        length = width = height = 1.0;
    }
    Box(double length,double height,double width){
        this.length = length;
        this.height = height;
        this.width = width;
    }
    Box(double side){
        length = width = height = side;
    }

    public double volume(){
        return width*height*length;
   }
}

public class Driver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //System.out.print("Enter length: ");
        //double length = sc.nextDouble();
        String input = JOptionPane.showInputDialog("enter length");
        double  length = Double.parseDouble(input);

        String h = JOptionPane.showInputDialog("enter height");
        double  height = Double.parseDouble(h);

        String w = JOptionPane.showInputDialog("enter weight");
        double  width = Double.parseDouble(w);


        Box b = new Box(length, height, width);

        JOptionPane.showMessageDialog(null,"Volume is : "+b.volume());
    }
}
