package pack1;

import java.util.Scanner;

public class Hostel {
    protected String hostelName;
    protected String hostelLocation;
    protected int noOfRooms;

    public void getHostelData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hostel name: ");
        hostelName = sc.nextLine();

        System.out.print("Enter location: ");
        hostelLocation = sc.nextLine();

        System.out.print("Enter number of rooms: ");
        noOfRooms = sc.nextInt();
    }

    public void printHostelData() {
        System.out.println("Hostel: " + hostelName);
        System.out.println("Location: " + hostelLocation);
        System.out.println("Rooms: " + noOfRooms);
    }
}