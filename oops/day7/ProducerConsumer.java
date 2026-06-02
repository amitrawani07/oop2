class Buffer{
    int item;
    boolean avialable = false;

    synchronized void produce(int val){
        while(avialable){
            try{
                wait();
            }catch(Exception e){
                System.out.println(e);
            }
        }

        item =val;
        avialable = true;

        System.out.println("produce item: "+item);
        notify();
    }

    synchronized void consumer(){
        while(!avialable){
            try{
                wait();
            }catch(Exception e){
                System.out.println(e);
            }
        }

        System.out.println("consumed item : "+item);
        avialable =false;
        notify();

    }
}

class Producer extends Thread{
    Buffer b;
    Producer(Buffer b){
        this.b = b;
    }

    public void run(){
        int i =1;
        while(true){
            b.produce(i);
            i++;
            try{
                Thread.sleep(1000);
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
}

class Consumer extends Thread{
    Buffer b;
    Consumer(Buffer b){
        this.b = b;
    }

    public void run(){
        while(true){
            b.consumer();
            try{
                Thread.sleep(1000);
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        Buffer b = new Buffer();
        Producer p = new Producer(b);
        Consumer c = new Consumer(b);

        p.start();
        c.start();
    }
}
