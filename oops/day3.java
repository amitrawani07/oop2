import java.util.Scanner;

class Matrix{
    int row,col;
    int mat[][];

    Matrix(int n){
        row = col = n;
        mat = new int[n][n];
    }
    Matrix(int r, int c) {
        row = r;
        col = c;
        mat = new int[r][c];
    }

    // Input
    void get_Data() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
    }

    void print_Mat() {
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }


    public static Matrix addToMatrix(Matrix m1,Matrix m2){
        Matrix result = new Matrix(m1.row);
        for(int i = 0; i < m1.row; i++) {
            for(int j = 0; j < m2.col; j++) {
               result.mat[i][j] = m1.mat[i][j] + m2.mat[i][j];
            }
        }
        return result;
    }
}

class Mathoperation{
    static double pi = 3.14;
    static double mul(double a, double b) {
        return a * b;
    }

    static double div(double a, double b) {
        return a / b;
    }
}

public class day3 {
    public static void main(String args[]){
        // int n = 2;
        // Matrix m1 = new Matrix(n);
        // m1.get_Data();
       

        // Matrix m2 = new Matrix(n);
        // m2.get_Data();

        // Matrix add = Matrix.addToMatrix(m1,m2);
        // add.print_Mat();

         Scanner sc = new Scanner(System.in);

        System.out.print("Enter diameter: ");
        double d = sc.nextDouble();
        double r = Mathoperation.mul(d,2);
        double area = Mathoperation.div(Mathoperation.mul(Mathoperation.pi , Mathoperation.mul(r,2)),2);
        System.out.println(area);
    }
}