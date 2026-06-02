package pack1;

import java.util.Scanner;

public class Student extends Hostel implements Department {

    private String studentName;
    private int regNo;
    private String electiveSubject;
    private double avgMarks;

    private String depName;
    private String depHead;

    public void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        studentName = sc.nextLine();

        System.out.print("Enter reg no: ");
        regNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter elective subject: ");
        electiveSubject = sc.nextLine();

        System.out.print("Enter avg marks: ");
        avgMarks = sc.nextDouble();

        // Call inherited + interface methods
        getHostelData();
        getDeptData();
    }

    public void printData() {
        System.out.println("\n--- STUDENT DETAILS ---");

        System.out.println("Name: " + studentName);
        System.out.println("Reg No: " + regNo);
        System.out.println("Subject: " + electiveSubject);
        System.out.println("Marks: " + avgMarks);

        printHostelData();
        printDeptData();
    }

    // Interface methods implementation
    public void getDeptData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter department name: ");
        depName = sc.nextLine();

        System.out.print("Enter department head: ");
        depHead = sc.nextLine();
    }

    public void printDeptData() {
        System.out.println("Department: " + depName);
        System.out.println("Head: " + depHead);
    }
}