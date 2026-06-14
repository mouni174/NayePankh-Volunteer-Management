package com.nayepankh;

import java.time.LocalDate;

/**
 * Represents a volunteer for the NayePankh Foundation.
 */
public class Volunteer extends Person {
    private String id;
    private int age;
    private LocalDate registrationDate;

    public Volunteer(String id, String name, int age, String email, String phone, String address, LocalDate registrationDate) {
        super(name, email, phone, address);
        this.id = id;
        this.age = age;
        this.registrationDate = registrationDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return super.getName();
    }

    public void setName(String name) {
        super.setName(name);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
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

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String toCsvRow() {
        return String.join(",",
                escapeCsv(id),
                escapeCsv(getName()),
                String.valueOf(age),
                escapeCsv(getEmail()),
                escapeCsv(getPhone()),
                escapeCsv(getAddress()),
                registrationDate.toString());
    }

    public static Volunteer fromCsvRow(String row) {
        String[] parts = row.split(",");
        if (parts.length != 7) {
            return null;
        }
        return new Volunteer(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3], parts[4], parts[5], LocalDate.parse(parts[6]));
    }

    @Override
    public String toString() {
        return "Volunteer{" +
                "id='" + id + '\'' +
                ", name='" + getName() + '\'' +
                ", age=" + age +
                ", email='" + getEmail() + '\'' +
                ", phone='" + getPhone() + '\'' +
                ", address='" + getAddress() + '\'' +
                ", registrationDate=" + registrationDate +
                '}';
    }
}
