import java.util.*;

class Buffer {

    Queue<Integer> queue = new LinkedList<>();
    int capacity = 3;

    synchronized void produce(int item) {

        while (queue.size() == capacity) {
            try {
                System.out.println("Buffer Full -> Producer Waiting");
                wait();
            } catch (InterruptedException e) {}
        }

        queue.add(item);

        System.out.println("Produced: " + item);

        notify();
    }

    synchronized void consume() {

        while (queue.isEmpty()) {
            try {
                System.out.println("Buffer Empty -> Consumer Waiting");
                wait();
            } catch (InterruptedException e) {}
        }

        int item = queue.remove();

        System.out.println("Consumed: " + item);

        notify();
    }
}

class Producer extends Thread {

    Buffer buffer;
    int arr[];

    Producer(Buffer buffer, int arr[]) {
        this.buffer = buffer;
        this.arr = arr;
    }

    public void run() {

        for (int x : arr) {

            buffer.produce(x);

            try {
                Thread.sleep(1000);
            } catch (Exception e) {}
        }
    }
}

class Consumer extends Thread {

    Buffer buffer;
    int n;

    Consumer(Buffer buffer, int n) {
        this.buffer = buffer;
        this.n = n;
    }

    public void run() {

        for (int i = 0; i < n; i++) {

            try {
                Thread.sleep(1500);
            } catch (Exception e) {}

            buffer.consume();
        }
    }
}

public class ProducerConsumer2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter values:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Buffer buffer = new Buffer();

        Producer p = new Producer(buffer, arr);
        Consumer c = new Consumer(buffer, n);

        p.start();
        c.start();
    }
}
