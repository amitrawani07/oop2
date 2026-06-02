//package day6;
import java.util.*;
public class exp {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        long fact[] = new long[26];
        fact[0] =1;
        for(int i=1;i<fact.length;i++){
            fact[i] = fact[i-1]*i;
        }
        try{
            System.out.println("enter value x");
            int x = sc.nextInt();
            if(x <0){
                throw new IllegalArgumentException("x must be positive");
            }
            if(x >= fact.length){
                throw new IllegalArgumentException("result will overflow");
            }
            System.out.println("factorial of "+ x + " is :"+fact[x]);
        }catch(IllegalArgumentException e){
            System.out.println("exception: "+e.getMessage());
        }
    }
}
