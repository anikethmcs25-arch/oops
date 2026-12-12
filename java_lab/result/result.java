package java_lab.result;


import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn, name;
    Integer marks;
    Result status;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks: ");
        marks = sc.nextInt();

        if (marks == -1)
            status = Result.ABSENT;
        else if (marks >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    void display() {
        int m = marks;  // Unboxing

        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + m);
        System.out.println("Result: " + status);
    }
}

public class result {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        Student s = new Student();

        s.accept();

        s.display();
    }
}
