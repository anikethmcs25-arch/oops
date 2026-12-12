package java_lab.hospital;


import java.io.*;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 id, T2 doctor) {
        patientID = id;
        doctorAssigned = doctor;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
    }
}

public class hospital {
    public static void main(String[] args) throws IOException {

        System.out.println("Name: Aniketh M");
        System.out.println("USN: 1WN25CS41");

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
            new PatientRecord<>();

        PatientRecord<String, String> p2 =
            new PatientRecord<>();

        System.out.println("\nEnter First Patient Details:");

        System.out.print("Enter Patient ID: ");
        String id1 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor1 = br.readLine();

        p1.addRecord(id1, doctor1);

        System.out.println("\nEnter Second Patient Details:");

        System.out.print("Enter Patient ID: ");
        String id2 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor2 = br.readLine();

        p2.addRecord(id2, doctor2);

        System.out.println("\nPatient Records:");

        p1.displayRecord();

        System.out.println();

        p2.displayRecord();
    }
}
