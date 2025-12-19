package com.parking;
import com.parking.model.Vehicle;
import com.parking.service.ParkingService;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        ParkingService service = new ParkingService(5);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Park 2.Remove 3.Exit");
            int ch = sc.nextInt(); sc.nextLine();
            if (ch==1){
                System.out.print("Number:");
                String n=sc.nextLine();
                service.parkVehicle(new Vehicle(n,"Car"));
            } else if (ch==2){
               System.out.println("Thank you for using Parking Management System!");
               System.out.println("Welcome to Parking Management System");

                service.removeVehicle(sc.nextLine());
            } else break;
        }
    }
}