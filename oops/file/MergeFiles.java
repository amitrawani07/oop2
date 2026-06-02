import java.io.*;
import java.util.*;

public class MergeFiles {
    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Usage: java MergeFiles file1.txt file2.txt output.txt");
            return;
        }

        String file1 = args[0];
        String file2 = args[1];
        String outputFile = args[2];

        ArrayList<Integer> numbers = new ArrayList<>();

        try {
            Scanner sc1 = new Scanner(new File(file1));

            while (sc1.hasNextInt()) {
                numbers.add(sc1.nextInt());
            }
            sc1.close();

            Scanner sc2 = new Scanner(new File(file2));

            while (sc2.hasNextInt()) {
                numbers.add(sc2.nextInt());
            }
            sc2.close();

            Collections.sort(numbers);

            PrintWriter pw = new PrintWriter(new FileWriter(outputFile));

            for (int num : numbers) {
                pw.print(num + " ");
            }

            pw.close();

            System.out.println("Files merged successfully into " + outputFile);

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}