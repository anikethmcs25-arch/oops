package java_lab.string;


import java.util.*;

public class strin {
    public static void main(String[] args) {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter Email Address: ");
        String email = sc.nextLine();

        System.out.println("\nLength: " + email.length());

        int pos = email.indexOf("@");

        String username = email.substring(0, pos);
        String domain = email.substring(pos + 1);

        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Valid BMSCE Email");
        else
            System.out.println("Not a BMSCE Email");

        System.out.println("Lowercase: " + email.toLowerCase());

        System.out.print("\nEnter Prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with bmsce.ac.in");
        else
            System.out.println("Email does not end with bmsce.ac.in");

        String updated = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in");

        System.out.println("Updated Email: " + updated);

        System.out.print("\nEnter Character or Sequence to Search: ");
        String search = sc.nextLine();

        if (email.contains(search))
            System.out.println("Email contains " + search);
        else
            System.out.println("Email does not contain " + search);

        System.out.println("Trimmed Email: " + email.trim());

        System.out.print("\nEnter Another Email: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both Emails are Identical");
        else
            System.out.println("Emails are Different");

        sc.close();
    }
}
