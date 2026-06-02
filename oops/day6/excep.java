//package day6;

import java.util.Scanner;

public class excep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("enter email");
            String email = sc.nextLine();
            if(!(email.contains("@")&& email.contains("."))){
                throw new Exception("invalid email");
            }
            System.out.println("valid email");
        }catch(Exception e){
            System.out.println("Exception: "+ e.getMessage());
        }
    }
}
