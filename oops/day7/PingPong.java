class PingThread extends Thread{
    public void run(){
        while(true){
            int space = (int)(Math.random()*20);
            for(int i=0;i<space;i++){
                System.out.print(" ");
            }
            System.out.println("Ping");

            try{
                Thread.sleep(1000);
            }catch(Exception e){
                System.out.println(e);
            }
        }
   }
}

class PongThread extends Thread{
    public void run(){
        while(true){
            int space = (int)(Math.random()*20);
            for(int i=0;i<space;i++){
                System.out.print(" ");
            }
            System.out.println("Pong");

            try{
                Thread.sleep(1000);
            }catch(Exception e){
                System.out.println(e);
            }
        }
   }
}

public class PingPong{
    public static void main(String[] args) {
        PingThread t1 = new PingThread();
        PongThread t2 = new PongThread();
        t1.start();
        t2.start();

    }
}