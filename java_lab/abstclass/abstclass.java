package java_lab.abstclass;


import java.util.Scanner;

abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Source ID: ");
        sourceId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Source Name: ");
        sourceName = sc.nextLine();

        System.out.print("Enter Energy Generated (kWh): ");
        energyGenerated = sc.nextDouble();
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class abstclass {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        EnergySource e;

        SolarEnergy s = new SolarEnergy();
        WindEnergy w = new WindEnergy();

        System.out.println("\nEnter Solar Energy Details:");
        s.accept();

        System.out.println("\nEnter Wind Energy Details:");
        w.accept();

        e = s;
        System.out.println("\nSolar Energy Details:");
        e.display();

        e = w;
        System.out.println("\nWind Energy Details:");
        e.display();
    }
}

