class MaxThread extends Thread {

    private int arr[];
    private int max;

    public MaxThread(int arr[]) {
        this.arr = arr;
    }

    public void run() {

        max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum Element = " + max);
    }

    public int getMax() {
        return max;
    }
}


class AvgThread extends Thread {

    private int arr[];
    private double avg;

    public AvgThread(int arr[]) {
        this.arr = arr;
    }

    public void run() {

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        avg = (double) sum / arr.length;

        System.out.println("Average = " + avg);
    }

    public double getAvg() {
        return avg;
    }
}


public class ArrayThread {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        MaxThread t1 = new MaxThread(arr);
        AvgThread t2 = new AvgThread(arr);

        // Start both threads
        t1.start();
        t2.start();

        try {

            // Wait for threads to complete
            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            System.out.println(e);
        }

        int max = t1.getMax();
        double avg = t2.getAvg();

        double result = max / avg;

        System.out.println("(Max / Avg) = " + result);
    }
}