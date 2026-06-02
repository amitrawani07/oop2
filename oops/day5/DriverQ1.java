import java.util.*;

abstract class ThreeDObject {
    protected double dim1, dim2, dim3;

    public ThreeDObject(double d1, double d2, double d3) {
        this.dim1 = d1;
        this.dim2 = d2;
        this.dim3 = d3;
    }

    abstract double volume();
    abstract double wholeSurfaceArea();
}

class Box extends ThreeDObject {

    public Box(double l, double b, double h) {
        super(l, b, h);
    }

    double volume() {
        return dim1 * dim2 * dim3;
    }

    double wholeSurfaceArea() {
        return 2 * (dim1*dim2 + dim2*dim3 + dim1*dim3);
    }
}

class Cube extends ThreeDObject {

    public Cube(double side) {
        super(side, 0, 0);
    }

    double volume() {
        return dim1 * dim1 * dim1;
    }

    double wholeSurfaceArea() {
        return 6 * dim1 * dim1;
    }
}

class Cylinder extends ThreeDObject {

    public Cylinder(double r, double h) {
        super(r, h, 0);
    }

    double volume() {
        return Math.PI * dim1 * dim1 * dim2;
    }

    double wholeSurfaceArea() {
        return 2 * Math.PI * dim1 * (dim1 + dim2);
    }
}

class Cone extends ThreeDObject {

    public Cone(double r, double h) {
        super(r, h, 0);
    }

    double volume() {
        return (1.0/3) * Math.PI * dim1 * dim1 * dim2;
    }

    double wholeSurfaceArea() {
        double l = Math.sqrt(dim1*dim1 + dim2*dim2);
        return Math.PI * dim1 * (dim1 + l);
    }
}


public class DriverQ1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- 3D OBJECT MENU ---");
            System.out.println("1. Box");
            System.out.println("2. Cube");
            System.out.println("3. Cylinder");
            System.out.println("4. Cone");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            ThreeDObject obj = null;

            switch (choice) {

                case 1:
                    System.out.print("Enter length, breadth, height: ");
                    obj = new Box(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter side: ");
                    obj = new Cube(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter radius and height: ");
                    obj = new Cylinder(sc.nextDouble(), sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Enter radius and height: ");
                    obj = new Cone(sc.nextDouble(), sc.nextDouble());
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            if (obj != null) {
                System.out.println("Volume = " + obj.volume());
                System.out.println("Surface Area = " + obj.wholeSurfaceArea());
            }

        } while (choice != 5);

        sc.close();
    }
}
