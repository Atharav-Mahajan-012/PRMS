import java.io.*;
import java.util.ArrayList;

public class Services {
    private ArrayList<Patient> patients = new ArrayList<>();
    private final String FILE_NAME = "patients.txt";

    public Services() {
        loadFromFile();
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
        saveToFile();
    }

    public ArrayList<Patient> getAllPatients() {
        return patients;
    }

    public void updatePatient(int index, Patient patient) {
        if (index >= 0 && index < patients.size()) {
            patients.set(index, patient);
            saveToFile();
        }
    }

    public void deletePatient(int index) {
        if (index >= 0 && index < patients.size()) {
            patients.remove(index);
            saveToFile();
        }
    }

    public Patient searchPatientById(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Patient p : patients) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file.");
        }
    }

    public void loadFromFile() {
        patients.clear();

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 6) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String gender = data[3];
                    String contact = data[4];
                    String disease = data[5];

                    patients.add(new Patient(id, name, age, gender, contact, disease));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading data from file.");
        }
    }
}