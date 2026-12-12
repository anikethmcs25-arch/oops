package java_lab.route;


import java.util.*;

public class route {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Stop Name: ");
                    String first = sc.nextLine();
                    stops.addFirst(first);
                    System.out.println("Stop Added Successfully");
                    break;

                case 2:
                    System.out.print("Enter Stop Name: ");
                    String last = sc.nextLine();
                    stops.addLast(last);
                    System.out.println("Stop Added Successfully");
                    break;

                case 3:
                    System.out.print("Enter Stop Name: ");
                    String stop = sc.nextLine();

                    System.out.print("Enter Position: ");
                    int pos = sc.nextInt();

                    if (pos >= 1 && pos <= stops.size() + 1) {
                        stops.add(pos - 1, stop);
                        System.out.println("Stop Added Successfully");
                    } else {
                        System.out.println("Invalid Position");
                    }
                    break;

                case 4:
                    System.out.print("Enter Stop Name to Remove: ");
                    String name = sc.nextLine();

                    if (stops.remove(name))
                        System.out.println("Stop Removed Successfully");
                    else
                        System.out.println("Stop Not Found");
                    break;

                case 5:
                    System.out.print("Enter Position to Remove: ");
                    int p = sc.nextInt();

                    if (p >= 1 && p <= stops.size()) {
                        stops.remove(p - 1);
                        System.out.println("Stop Removed Successfully");
                    } else {
                        System.out.println("Invalid Position");
                    }
                    break;

                case 6:
                    System.out.print("Enter Stop to Search: ");
                    String search = sc.nextLine();

                    if (stops.contains(search))
                        System.out.println("Stop Found");
                    else
                        System.out.println("Stop Not Found");
                    break;

                case 7:
                    System.out.println("Bus Route:");
                    for (String s : stops) {
                        System.out.println(s);
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);

        sc.close();
    }
}
