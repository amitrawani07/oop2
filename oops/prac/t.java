import java.util.*;

class OddThread extends Thread{
    public void run(){
        for(int i=1;i<=10;i+=2){
            System.out.println("table of "+i);
            for(int j=1;j<=10;j++){
                System.out.println(i+"x"+j +"= "+i*j);
            }
        }
    }
}

class EvenThread extends Thread{
    public void run(){
        for(int i=2;i<=10;i += 2){
            System.out.println("table of "+i);
            for(int j=1;j<=10;j++){
                System.out.println(i+"x"+j +"= "+i*j);
            }
        }
    }
}

public class t {
    public static void main(String[] args) {
        EvenThread e = new EvenThread();
        OddThread o = new OddThread();
        e.start();
        try{
            e.join();
        }catch(InterruptedException ex){
            System.out.println("msg :"+ex.getMessage());
        }
        o.start();
    }
}
