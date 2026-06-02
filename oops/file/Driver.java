//package file;
import java.io.*;
//import java.io.File;
//import java.io.IOException;
import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        File myfile = new File("my2.txt");
        /*try{
            myfile.createNewFile();
        }catch(IOException e){
            System.out.println("file cannot be made "+e.getMessage());
        }*/

        /*try{
            FileWriter filewriter = new FileWriter("my.txt");
        filewriter.write("hello my name is amit");
        filewriter.close();
        }catch(IOException e){
            System.out.println("msg "+e.getMessage());
        }*/
        try{
        Scanner sc = new Scanner(myfile);
        int wordCount = 0;
        int charCount = 0;
        while(sc.hasNextLine()){
            String line = sc.nextLine();
            System.out.println(line);

            charCount += line.length();

            String word[] = line.trim().split("\\s+");
            if(!line.trim().isEmpty()){
                wordCount += word.length;
            }

        }
        sc.close();

        System.out.println("total word = "+wordCount);
        System.out.println("total charcter = "+charCount);
        }catch(FileNotFoundException e){
            System.out.println("msg :"+e.getMessage());
        }
        
    }
}
