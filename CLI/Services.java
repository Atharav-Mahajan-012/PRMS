import java.util.*;
import java.io.*;

public class Services {
    static ArrayList<Patient> patients = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        Patient p = new Patient(id, name, age, gender, contact, disease);
        patients.add(p);

        System.out.println("Patient added successfully.");
    }

    public static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        System.out.println("\n--- Patient Records ---");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    public static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Patient p : patients) {
            if (p.getId() == id) {
                System.out.print("Enter New Name: ");
                p.setName(sc.nextLine());

                System.out.print("Enter New Age: ");
                p.setAge(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter New Gender: ");
                p.setGender(sc.nextLine());

                System.out.print("Enter New Contact: ");
                p.setContact(sc.nextLine());

                System.out.print("Enter New Disease: ");
                p.setDisease(sc.nextLine());

                System.out.println("Patient updated successfully.");
                return;
            }
        }

        System.out.println("Patient ID not found.");
    }

    public static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        Patient patientToRemove = null;

        for (Patient p : patients) {
            if (p.getId() == id) {
                patientToRemove = p;
                break;
            }
        }

        if (patientToRemove != null) {
            patients.remove(patientToRemove);
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient ID not found.");
        }
    }

    public static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Patient p : patients) {
            if (p.getId() == id) {
                System.out.println("Patient Found:");
                System.out.println(p);
                return;
            }
        }

        System.out.println("Patient ID not found.");
    }

    public static void savePatients() {
        try {
            PrintWriter writer = new PrintWriter("patients.txt");

            for (Patient p : patients) {
                writer.println(
                    p.getId() + "," +
                    p.getName() + "," +
                    p.getAge() + "," +
                    p.getGender() + "," +
                    p.getContact() + "," +
                    p.getDisease()
                );
            }

            writer.close();
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static void loadPatients() {
        try {
            File file = new File("patients.txt");

            if (!file.exists()) {
                return;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 6) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String gender = data[3];
                    String contact = data[4];
                    String disease = data[5];

                    Patient p = new Patient(id, name, age, gender, contact, disease);
                    patients.add(p);
                }
            }

            fileScanner.close();
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}