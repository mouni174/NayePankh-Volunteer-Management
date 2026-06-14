package com.nayepankh;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles loading and saving data to CSV files.
 */
public class FileManager {
    private final Path volunteerFile;
    private final Path donorFile;
    private final Path donationFile;

    public FileManager(Path volunteerFile, Path donorFile, Path donationFile) {
        this.volunteerFile = volunteerFile;
        this.donorFile = donorFile;
        this.donationFile = donationFile;
    }

    public List<Volunteer> loadVolunteers() {
        try {
            if (!Files.exists(volunteerFile)) {
                Files.createDirectories(volunteerFile.getParent());
                Files.createFile(volunteerFile);
            }
            return Files.lines(volunteerFile)
                    .filter(line -> !line.isBlank())
                    .map(Volunteer::fromCsvRow)
                    .filter(v -> v != null)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Donor> loadDonors() {
        try {
            if (!Files.exists(donorFile)) {
                Files.createDirectories(donorFile.getParent());
                Files.createFile(donorFile);
            }
            return Files.lines(donorFile)
                    .filter(line -> !line.isBlank())
                    .map(Donor::fromCsvRow)
                    .filter(d -> d != null)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Donation> loadDonations() {
        try {
            if (!Files.exists(donationFile)) {
                Files.createDirectories(donationFile.getParent());
                Files.createFile(donationFile);
            }
            return Files.lines(donationFile)
                    .filter(line -> !line.isBlank())
                    .map(Donation::fromCsvRow)
                    .filter(d -> d != null)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void saveVolunteers(List<Volunteer> volunteers) {
        try {
            Files.write(volunteerFile, volunteers.stream().map(Volunteer::toCsvRow).collect(Collectors.toList()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveDonors(List<Donor> donors) {
        try {
            Files.write(donorFile, donors.stream().map(Donor::toCsvRow).collect(Collectors.toList()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveDonations(List<Donation> donations) {
        try {
            Files.write(donationFile, donations.stream().map(Donation::toCsvRow).collect(Collectors.toList()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
