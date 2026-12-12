package java_lab.intrfc;


import java.util.Scanner;

interface ParkingCharge {
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle Number: ");
        vehicleNumber = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        vehicleType = sc.nextLine();

        System.out.print("Enter Parking Hours: ");
        parkingHours = sc.nextInt();
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    double charge;

    public void calculateCharge() {
        if (parkingHours <= 2)
            charge = parkingHours * 20;
        else
            charge = (2 * 20) + (parkingHours - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs. " + charge);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    double charge;

    public void calculateCharge() {
        if (parkingHours <= 2)
            charge = parkingHours * 50;
        else
            charge = (2 * 50) + (parkingHours - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs. " + charge);
    }
}

public class intrfc {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        Scanner sc = new Scanner(System.in);

        ParkingCharge p;

        System.out.println("\n1. Two Wheeler");
        System.out.println("2. Four Wheeler");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            TwoWheeler t = new TwoWheeler();

            System.out.println("\nEnter Two Wheeler Details:");
            t.accept();
            t.calculateCharge();

            p = t;
            System.out.println("\nParking Details:");
            p.displayParkingDetails();

        } else if (choice == 2) {
            FourWheeler f = new FourWheeler();

            System.out.println("\nEnter Four Wheeler Details:");
            f.accept();
            f.calculateCharge();

            p = f;
            System.out.println("\nParking Details:");
            p.displayParkingDetails();

        } else {
            System.out.println("Invalid Choice");
        }
    }
}
