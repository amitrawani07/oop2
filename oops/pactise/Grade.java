import java.util.Scanner;
import javax.swing.JOptionPane;

class Grader{
    private int score;
    Grader(int score){
        this.score = score;
    }
    public char letterGrade(){
        if(score > 90){
            return 'O';
        }else if(score >80){
           return 'E';
        }else if(score > 70){
            return 'A';
        }else if(score > 60){
            return'B';
        }else if(score > 50){
            return 'C';
        }else if(score > 40){
            return 'D';
        }else{
            return 'F';
        }
    }
}

public class Grade{
    public static void main(String[] args) {
        //System.out.println("enter your marks");
        Scanner sc = new Scanner(System.in);
        boolean correct = false;
        int score = 0;
        while(!correct){
            String input = JOptionPane.showInputDialog("Enter your marks");
            score = Integer.parseInt(input);
            if(score < 0 || score > 100){
              // System.out.println("invalid marks enter marks again");
              JOptionPane.showMessageDialog(null,"invalid marks enter again");
            }
           if(score >= 0 && score <= 100){
             correct = true;
           }
        }
        Grader test = new Grader(score);
        char ch = test.letterGrade();
        JOptionPane.showMessageDialog(null,"your grade is : "+ch);
    }
}