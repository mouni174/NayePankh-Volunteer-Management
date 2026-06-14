package com.nayepankh;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Main graphical interface for NayePankh Foundation management.
 */
public class MainGUI extends JFrame {
    private final FileManager fileManager;
    private final List<Volunteer> volunteers;
    private final List<Donor> donors;
    private final List<Donation> donations;

    private final JTable table;
    private final DefaultTableModel tableModel;
    private final JLabel statusLabel;

    public MainGUI() {
        super("NayePankh Foundation Volunteer & Donation Management");

        Path dataPath = Path.of(System.getProperty("user.home"), "NayePankhData");
        fileManager = new FileManager(dataPath.resolve("volunteers.csv"), dataPath.resolve("donors.csv"), dataPath.resolve("donations.csv"));
        volunteers = new ArrayList<>(fileManager.loadVolunteers());
        donors = new ArrayList<>(fileManager.loadDonors());
        donations = new ArrayList<>(fileManager.loadDonations());
        syncDonorDonations();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        JPanel buttonPanel = new JPanel(new GridLayout(8, 1, 8, 8));

        JButton addVolunteerButton = new JButton("Add Volunteer");
        JButton viewVolunteersButton = new JButton("View Volunteers");
        JButton editVolunteerButton = new JButton("Edit Volunteer");
        JButton deleteVolunteerButton = new JButton("Delete Volunteer");
        JButton addDonationButton = new JButton("Add Donation");
        JButton viewDonationsButton = new JButton("View Donations");
        JButton searchButton = new JButton("Search Records");
        JButton reportButton = new JButton("Generate Report");

        buttonPanel.add(addVolunteerButton);
        buttonPanel.add(viewVolunteersButton);
        buttonPanel.add(editVolunteerButton);
        buttonPanel.add(deleteVolunteerButton);
        buttonPanel.add(addDonationButton);
        buttonPanel.add(viewDonationsButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(reportButton);

        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);

        statusLabel = new JLabel("Ready.");

        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        mainPanel.add(statusLabel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        addVolunteerButton.addActionListener(this::showAddVolunteerDialog);
        viewVolunteersButton.addActionListener(e -> showVolunteerTable(volunteers));
        editVolunteerButton.addActionListener(e -> showEditVolunteerDialog());
        deleteVolunteerButton.addActionListener(e -> deleteSelectedVolunteer());
        addDonationButton.addActionListener(this::showAddDonationDialog);
        viewDonationsButton.addActionListener(e -> showDonationTable(donations));
        searchButton.addActionListener(this::showSearchDialog);
        reportButton.addActionListener(this::generateReport);
    }

    private void showEditVolunteerDialog() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Select a volunteer row from the table to edit.", "Edit Volunteer", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String id = tableModel.getValueAt(selectedRow, 0).toString();
        Optional<Volunteer> optionalVolunteer = findVolunteerById(id);
        if (optionalVolunteer.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Volunteer not found.", "Edit Volunteer", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Volunteer volunteer = optionalVolunteer.get();

        JTextField nameField = new JTextField(volunteer.getName());
        JTextField ageField = new JTextField(String.valueOf(volunteer.getAge()));
        JTextField emailField = new JTextField(volunteer.getEmail());
        JTextField phoneField = new JTextField(volunteer.getPhone());
        JTextField addressField = new JTextField(volunteer.getAddress());

        Object[] fields = {
                "ID:", new JLabel(volunteer.getId()),
                "Name:", nameField,
                "Age:", ageField,
                "Email:", emailField,
                "Phone:", phoneField,
                "Address:", addressField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Edit Volunteer", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String address = addressField.getText().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                throw new IllegalArgumentException("All fields are required.");
            }

            volunteer.setName(name);
            volunteer.setAge(age);
            volunteer.setEmail(email);
            volunteer.setPhone(phone);
            volunteer.setAddress(address);
            fileManager.saveVolunteers(volunteers);
            statusLabel.setText("Volunteer updated successfully.");
            showVolunteerTable(volunteers);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a valid number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedVolunteer() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Select a volunteer row from the table to delete.", "Delete Volunteer", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String id = tableModel.getValueAt(selectedRow, 0).toString();
        Optional<Volunteer> optionalVolunteer = findVolunteerById(id);
        if (optionalVolunteer.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Volunteer not found.", "Delete Volunteer", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete volunteer " + id + "?", "Delete Volunteer", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        volunteers.remove(optionalVolunteer.get());
        fileManager.saveVolunteers(volunteers);
        statusLabel.setText("Volunteer deleted successfully.");
        showVolunteerTable(volunteers);
    }

    private void showAddVolunteerDialog(ActionEvent event) {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField addressField = new JTextField();

        Object[] fields = {
                "ID:", idField,
                "Name:", nameField,
                "Age:", ageField,
                "Email:", emailField,
                "Phone:", phoneField,
                "Address:", addressField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Register Volunteer", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String address = addressField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                throw new IllegalArgumentException("All fields are required.");
            }

            if (findVolunteerById(id).isPresent()) {
                throw new IllegalArgumentException("Volunteer ID already exists.");
            }

            Volunteer volunteer = new Volunteer(id, name, age, email, phone, address, LocalDate.now());
            volunteers.add(volunteer);
            fileManager.saveVolunteers(volunteers);
            statusLabel.setText("Volunteer added successfully.");
            showVolunteerTable(volunteers);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a valid number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAddDonationDialog(ActionEvent event) {
        JTextField donorNameField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField dateField = new JTextField(LocalDate.now().toString());
        JTextField purposeField = new JTextField();

        Object[] fields = {
                "Donor Name:", donorNameField,
                "Amount:", amountField,
                "Date (YYYY-MM-DD):", dateField,
                "Purpose:", purposeField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Donation", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String donorName = donorNameField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());
            LocalDate date = LocalDate.parse(dateField.getText().trim());
            String purpose = purposeField.getText().trim();

            if (donorName.isEmpty() || purpose.isEmpty()) {
                throw new IllegalArgumentException("Donor name and purpose are required.");
            }
            if (amount <= 0) {
                throw new IllegalArgumentException("Donation amount must be greater than zero.");
            }

            Donation donation = new Donation(donorName, amount, date, purpose);
            donations.add(donation);
            fileManager.saveDonations(donations);
            addOrUpdateDonor(donorName, donation);
            fileManager.saveDonors(donors);
            statusLabel.setText("Donation recorded successfully.");
            showDonationTable(donations);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a valid number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to save donation. Please check input.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addOrUpdateDonor(String donorName, Donation donation) {
        Optional<Donor> optionalDonor = donors.stream()
                .filter(d -> d.getName().equalsIgnoreCase(donorName))
                .findFirst();
        if (optionalDonor.isPresent()) {
            optionalDonor.get().addDonation(donation);
        } else {
            Donor donor = new Donor(donorName, "unknown@example.com", "unknown", "unknown");
            donor.addDonation(donation);
            donors.add(donor);
        }
    }

    private void syncDonorDonations() {
        donors.forEach(donor -> donor.getDonations().clear());
        for (Donation donation : donations) {
            donors.stream()
                    .filter(d -> d.getName().equalsIgnoreCase(donation.getDonorName()))
                    .findFirst()
                    .ifPresent(donor -> donor.addDonation(donation));
        }
    }

    private void showVolunteerTable(List<Volunteer> volunteerList) {
        String[] columns = {"ID", "Name", "Age", "Email", "Phone", "Address", "Registration Date"};
        Object[][] rows = volunteerList.stream()
                .map(v -> new Object[]{v.getId(), v.getName(), v.getAge(), v.getEmail(), v.getPhone(), v.getAddress(), v.getRegistrationDate()})
                .toArray(Object[][]::new);
        tableModel.setDataVector(rows, columns);
        statusLabel.setText("Showing volunteers.");
    }

    private void showDonationTable(List<Donation> donationList) {
        String[] columns = {"Donor Name", "Amount", "Date", "Purpose"};
        Object[][] rows = donationList.stream()
                .map(d -> new Object[]{d.getDonorName(), d.getAmount(), d.getDate(), d.getPurpose()})
                .toArray(Object[][]::new);
        tableModel.setDataVector(rows, columns);
        statusLabel.setText("Showing donations.");
    }

    private void showSearchDialog(ActionEvent event) {
        String[] options = {"Search Volunteer by ID", "Search Volunteer by Name", "Search Donor by Name", "Search Donation by Amount", "Search Donation by Date"};
        String selected = (String) JOptionPane.showInputDialog(this, "Choose search type:", "Search Records", JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (selected == null) {
            return;
        }

        switch (selected) {
            case "Search Volunteer by ID" -> searchVolunteerById();
            case "Search Volunteer by Name" -> searchVolunteerByName();
            case "Search Donor by Name" -> searchDonorByName();
            case "Search Donation by Amount" -> searchDonationByAmount();
            case "Search Donation by Date" -> searchDonationByDate();
            default -> statusLabel.setText("Search cancelled.");
        }
    }

    private void searchVolunteerById() {
        String id = JOptionPane.showInputDialog(this, "Enter volunteer ID:");
        if (id == null || id.isBlank()) {
            return;
        }
        volunteers.stream()
                .filter(v -> v.getId().equalsIgnoreCase(id.trim()))
                .findFirst()
                .ifPresentOrElse(v -> showVolunteerTable(List.of(v)), () -> JOptionPane.showMessageDialog(this, "Volunteer not found."));
    }

    private void searchVolunteerByName() {
        String name = JOptionPane.showInputDialog(this, "Enter volunteer name:");
        if (name == null || name.isBlank()) {
            return;
        }
        List<Volunteer> results = volunteers.stream()
                .filter(v -> v.getName().toLowerCase().contains(name.trim().toLowerCase()))
                .collect(Collectors.toList());
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No volunteers found.");
        } else {
            showVolunteerTable(results);
        }
    }

    private void searchDonorByName() {
        String name = JOptionPane.showInputDialog(this, "Enter donor name:");
        if (name == null || name.isBlank()) {
            return;
        }
        List<Donor> results = donors.stream()
                .filter(d -> d.getName().toLowerCase().contains(name.trim().toLowerCase()))
                .collect(Collectors.toList());
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No donors found.");
        } else {
            String[] columns = {"Name", "Email", "Phone", "Address", "Total Donated"};
            Object[][] rows = results.stream()
                    .map(d -> new Object[]{d.getName(), d.getEmail(), d.getPhone(), d.getAddress(), d.getTotalDonated()})
                    .toArray(Object[][]::new);
            tableModel.setDataVector(rows, columns);
            statusLabel.setText("Showing donors.");
        }
    }

    private void searchDonationByAmount() {
        String input = JOptionPane.showInputDialog(this, "Enter donation amount:");
        if (input == null || input.isBlank()) {
            return;
        }
        try {
            double amount = Double.parseDouble(input.trim());
            List<Donation> results = donations.stream()
                    .filter(d -> d.getAmount() == amount)
                    .collect(Collectors.toList());
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No donations found.");
            } else {
                showDonationTable(results);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a valid number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchDonationByDate() {
        String input = JOptionPane.showInputDialog(this, "Enter donation date (YYYY-MM-DD):");
        if (input == null || input.isBlank()) {
            return;
        }
        try {
            LocalDate date = LocalDate.parse(input.trim());
            List<Donation> results = donations.stream()
                    .filter(d -> d.getDate().equals(date))
                    .collect(Collectors.toList());
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No donations found.");
            } else {
                showDonationTable(results);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter date in YYYY-MM-DD format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateReport(ActionEvent event) {
        String reportText = ReportGenerator.generateReport(volunteers, donors, donations);
        Path reportPath = Path.of(System.getProperty("user.home"), "NayePankhData", "report.txt");
        try {
            ReportGenerator.saveReport(reportPath, reportText);
            JOptionPane.showMessageDialog(this, "Report generated and saved to " + reportPath);
            statusLabel.setText("Report generated.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save report.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Optional<Volunteer> findVolunteerById(String id) {
        return volunteers.stream().filter(v -> v.getId().equalsIgnoreCase(id.trim())).findFirst();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}
