package com.nayepankh;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.OptionalDouble;

/**
 * Generates summary reports for volunteers and donations.
 */
public class ReportGenerator {
    public static String generateReport(List<Volunteer> volunteers, List<Donor> donors, List<Donation> donations) {
        int totalVolunteers = volunteers.size();
        int totalDonors = donors.size();
        double totalCollected = donations.stream().mapToDouble(Donation::getAmount).sum();
        OptionalDouble highestDonation = donations.stream().mapToDouble(Donation::getAmount).max();

        StringBuilder builder = new StringBuilder();
        builder.append("NayePankh Foundation Report\n");
        builder.append("==============================\n");
        builder.append("Total volunteers: ").append(totalVolunteers).append("\n");
        builder.append("Total donors: ").append(totalDonors).append("\n");
        builder.append("Total donations collected: Rs. ").append(String.format("%.2f", totalCollected)).append("\n");
        builder.append("Highest donation amount: Rs. ").append(String.format("%.2f", highestDonation.orElse(0.0))).append("\n");
        builder.append("Report date: ").append(LocalDate.now()).append("\n");
        return builder.toString();
    }

    public static void saveReport(Path path, String reportText) throws IOException {
        Files.writeString(path, reportText);
    }
}
