package java_lab;

import java.util.*;

class Employee {
    int id;
    String name;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
}

class Manager extends Employee {
    String department;
    int teamSize;

    void acceptManager() {
        accept();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Department: ");
        department = sc.nextLine();

        System.out.print("Enter Team Size: ");
        teamSize = sc.nextInt();
    }

    void displayManager() {
        display();
        System.out.println("Department: " + department);
        System.out.println("Team Size: " + teamSize);
    }
}

public class inheritancee {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        Employee e = new Employee();
        Manager m = new Manager();

        System.out.println("\nEnter Employee Details:");
        e.accept();

        System.out.println("\nEnter Manager Details:");
        m.acceptManager();

        System.out.println("\nEmployee Details:");
        e.display();

        System.out.println("\nManager Details:");
        m.displayManager();
    }
}
