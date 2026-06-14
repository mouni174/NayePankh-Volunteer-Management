package com.nayepankh;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a donor and their donation details.
 */
public class Donor extends Person {
    private List<Donation> donations = new ArrayList<>();

    public Donor(String name, String email, String phone, String address) {
        super(name, email, phone, address);
    }

    public String getName() {
        return super.getName();
    }

    public void setName(String name) {
        super.setName(name);
    }

    public String getEmail() {
        return super.getEmail();
    }

    public void setEmail(String email) {
        super.setEmail(email);
    }

    public String getPhone() {
        return super.getPhone();
    }

    public void setPhone(String phone) {
        super.setPhone(phone);
    }

    public String getAddress() {
        return super.getAddress();
    }

    public void setAddress(String address) {
        super.setAddress(address);
    }

    public List<Donation> getDonations() {
        return donations;
    }

    public void addDonation(Donation donation) {
        this.donations.add(donation);
    }

    public double getTotalDonated() {
        return donations.stream().mapToDouble(Donation::getAmount).sum();
    }

    public String toCsvRow() {
        return String.join(",", escapeCsv(getName()), escapeCsv(getEmail()), escapeCsv(getPhone()), escapeCsv(getAddress()));
    }

    public static Donor fromCsvRow(String row) {
        String[] parts = row.split(",");
        if (parts.length != 4) {
            return null;
        }
        return new Donor(parts[0], parts[1], parts[2], parts[3]);
    }

    @Override
    public String toString() {
        return "Donor{" +
                "name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", phone='" + getPhone() + '\'' +
                ", address='" + getAddress() + '\'' +
                '}';
    }
}
