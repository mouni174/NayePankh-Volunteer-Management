package com.nayepankh;

import java.time.LocalDate;

/**
 * Represents a donation record.
 */
public class Donation {
    private String donorName;
    private double amount;
    private LocalDate date;
    private String purpose;

    public Donation(String donorName, double amount, LocalDate date, String purpose) {
        this.donorName = donorName;
        this.amount = amount;
        this.date = date;
        this.purpose = purpose;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String toCsvRow() {
        return String.join(",", donorName, String.valueOf(amount), date.toString(), purpose);
    }

    public static Donation fromCsvRow(String row) {
        String[] parts = row.split(",");
        if (parts.length != 4) {
            return null;
        }
        return new Donation(parts[0], Double.parseDouble(parts[1]), LocalDate.parse(parts[2]), parts[3]);
    }

    @Override
    public String toString() {
        return "Donation{" +
                "donorName='" + donorName + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                ", purpose='" + purpose + '\'' +
                '}';
    }
}
