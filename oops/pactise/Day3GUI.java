import javax.swing.JOptionPane;

class Mathoperation {
    static double pi = 3.14;

    static double mul(double a, double b) {
        return a * b;
    }

    static double div(double a, double b) {
        return a / b;
    }
}

public class Day3GUI {
    public static void main(String[] args) {

        // Input Dialog
        String input = JOptionPane.showInputDialog("Enter diameter:");

        double d = Double.parseDouble(input);

        double r = Mathoperation.div(d, 2); // radius = diameter / 2

        double area = Mathoperation.mul(
                Mathoperation.pi,
                Mathoperation.mul(r, r)
        );

        // Output Dialog
        JOptionPane.showMessageDialog(
                null,
                "Area of Circle = " + area
        );
    }
}