import java.util.*;

public class PMS {
    public static void main(String[] args) {
        Services.loadPatients();

        int choice;

        do {
            System.out.println("\n===== Patient Record Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Search Patient");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = Services.sc.nextInt();
            Services.sc.nextLine();

            switch (choice) {
                case 1:
                    Services.addPatient();
                    Services.savePatients();
                    break;
                case 2:
                    Services.viewPatients();
                    break;
                case 3:
                    Services.updatePatient();
                    Services.savePatients();
                    break;
                case 4:
                    Services.deletePatient();
                    Services.savePatients();
                    break;
                case 5:
                    Services.searchPatient();
                    break;
                case 6:
                    Services.savePatients();
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);
    }
}
 // javac Patient.java Services.java PMS.java && java PMS  to run the cli file
