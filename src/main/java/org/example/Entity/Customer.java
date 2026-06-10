package org.example.Entity;

import java.sql.*;

public class Customer {
    private int id;
    private String firstName;
    private String lastName;
    private String street;
    private int houseNr;
    private String addressAddition;
    private String postalCode;
    private String city;
    private String country;
    private String email;
    private Timestamp registeredSince;
    private boolean newsletterSubscription;

    public Customer(int id,
                    String firstName,
                    String lastName,
                    String street,
                    int houseNr,
                    String addressAddition,
                    String postalCode,
                    String city,
                    String country,
                    String email,
                    Timestamp registeredSince,
                    boolean newsletterSubscription) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.street = street;
        this.houseNr = houseNr;
        this.addressAddition = addressAddition;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
        this.email = email;
        this.registeredSince = registeredSince;
        this.newsletterSubscription = newsletterSubscription;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public int getHouseNr() { return houseNr; }
    public void setHouseNr(int houseNr) { this.houseNr = houseNr; }
    public String getAddressAddition() { return addressAddition; }
    public void setAddressAddition(String addressAddition) { this.addressAddition = addressAddition; }
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Timestamp getRegisteredSince() { return registeredSince; }
    public void setRegisteredSince(Timestamp registeredSince) { this.registeredSince = registeredSince; }
    public boolean isNewsletterSubscription() { return newsletterSubscription; }
    public void setNewsletterSubscription(boolean newsletterSubscription) { this.newsletterSubscription = newsletterSubscription; }

    @Override
    public String toString() {
        return String.format(
                "\n%-4d | %-14s | %-14s | %-30s | %-5s | %-14s | %-8s | %-20s | %-25s | %-30s | %-20s | %-5s",
                id,
                firstName,
                lastName,
                street,
                houseNr,
                (addressAddition == null ? "" : addressAddition),
                postalCode,
                city,
                country,
                email,
                registeredSince,
                newsletterSubscription
        );
    }

}
