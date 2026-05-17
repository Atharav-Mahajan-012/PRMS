import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PMSgui extends JFrame implements ActionListener {

    JLabel titleLabel, idLabel, nameLabel, ageLabel, genderLabel, contactLabel, diseaseLabel;
    JTextField idField, nameField, ageField, genderField, contactField, diseaseField;
    JButton addButton, updateButton, deleteButton, clearButton, searchButton;
    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;

    Services services = new Services();

    public PMSgui() {
        setTitle("MediTrack - Patient Record Management System");
        setSize(950, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        titleLabel = new JLabel("Patient Record Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(250, 20, 450, 30);
        add(titleLabel);

        idLabel = new JLabel("Patient ID:");
        nameLabel = new JLabel("Name:");
        ageLabel = new JLabel("Age:");
        genderLabel = new JLabel("Gender:");
        contactLabel = new JLabel("Contact:");
        diseaseLabel = new JLabel("Disease:");

        idLabel.setBounds(50, 80, 100, 25);
        nameLabel.setBounds(50, 120, 100, 25);
        ageLabel.setBounds(50, 160, 100, 25);
        genderLabel.setBounds(50, 200, 100, 25);
        contactLabel.setBounds(50, 240, 100, 25);
        diseaseLabel.setBounds(50, 280, 100, 25);

        add(idLabel);
        add(nameLabel);
        add(ageLabel);
        add(genderLabel);
        add(contactLabel);
        add(diseaseLabel);

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        genderField = new JTextField();
        contactField = new JTextField();
        diseaseField = new JTextField();

        idField.setBounds(150, 80, 200, 25);
        nameField.setBounds(150, 120, 200, 25);
        ageField.setBounds(150, 160, 200, 25);
        genderField.setBounds(150, 200, 200, 25);
        contactField.setBounds(150, 240, 200, 25);
        diseaseField.setBounds(150, 280, 200, 25);

        add(idField);
        add(nameField);
        add(ageField);
        add(genderField);
        add(contactField);
        add(diseaseField);

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");
        searchButton = new JButton("Search");

        addButton.setBounds(40, 340, 80, 30);
        updateButton.setBounds(130, 340, 90, 30);
        deleteButton.setBounds(230, 340, 90, 30);
        clearButton.setBounds(330, 340, 80, 30);
        searchButton.setBounds(420, 340, 90, 30);

        add(addButton);
        add(updateButton);
        add(deleteButton);
        add(clearButton);
        add(searchButton);

        addButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        clearButton.addActionListener(this);
        searchButton.addActionListener(this);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "Patient ID", "Name", "Age", "Gender", "Contact", "Disease"
        });

        table = new JTable(model);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(400, 80, 500, 230);
        add(scrollPane);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                ageField.setText(model.getValueAt(row, 2).toString());
                genderField.setText(model.getValueAt(row, 3).toString());
                contactField.setText(model.getValueAt(row, 4).toString());
                diseaseField.setText(model.getValueAt(row, 5).toString());
            }
        });

        loadTableData();
        setVisible(true);
    }

    public void loadTableData() {
        model.setRowCount(0);
        ArrayList<Patient> patients = services.getAllPatients();

        for (Patient p : patients) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getAge(),
                    p.getGender(),
                    p.getContact(),
                    p.getDisease()
            });
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            addPatient();
        } else if (e.getSource() == updateButton) {
            updatePatient();
        } else if (e.getSource() == deleteButton) {
            deletePatient();
        } else if (e.getSource() == clearButton) {
            clearFields();
        } else if (e.getSource() == searchButton) {
            searchPatient();
        }
    }

    private void addPatient() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = genderField.getText();
            String contact = contactField.getText();
            String disease = diseaseField.getText();

            if (name.isEmpty() || gender.isEmpty() || contact.isEmpty() || disease.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            Patient patient = new Patient(id, name, age, gender, contact, disease);
            services.addPatient(patient);
            loadTableData();
            JOptionPane.showMessageDialog(this, "Patient added successfully.");
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID and Age must be numbers.");
        }
    }

    private void updatePatient() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                String contact = contactField.getText();
                String disease = diseaseField.getText();

                Patient updatedPatient = new Patient(id, name, age, gender, contact, disease);
                services.updatePatient(selectedRow, updatedPatient);
                loadTableData();
                JOptionPane.showMessageDialog(this, "Patient updated successfully.");
                clearFields();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID and Age must be numbers.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a row to update.");
        }
    }

    private void deletePatient() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow >= 0) {
            services.deletePatient(selectedRow);
            loadTableData();
            JOptionPane.showMessageDialog(this, "Patient deleted successfully.");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
        }
    }

    private void searchPatient() {
        try {
            int id = Integer.parseInt(idField.getText());
            Patient p = services.searchPatientById(id);

            if (p != null) {
                nameField.setText(p.getName());
                ageField.setText(String.valueOf(p.getAge()));
                genderField.setText(p.getGender());
                contactField.setText(p.getContact());
                diseaseField.setText(p.getDisease());
                JOptionPane.showMessageDialog(this, "Patient found.");
            } else {
                JOptionPane.showMessageDialog(this, "Patient not found.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid numeric ID to search.");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        genderField.setText("");
        contactField.setText("");
        diseaseField.setText("");
        table.clearSelection();
    }

    public static void main(String[] args) {
        new PMSgui();
    }
}