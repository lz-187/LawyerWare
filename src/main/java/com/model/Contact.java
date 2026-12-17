package com.model;

public class Contact {
    private String fullName;
    private Double id;
    private String phoneNumber;
    private String teamsEmail;
    private String email;

    public Contact(){}

    public Contact(String fullName, Double id, String phoneNumber, String teamsEmail, String email) {
        this.fullName = fullName;
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.teamsEmail = teamsEmail;
        this.email = email;
    }


    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Double getId() {
        return id;
    }

    public void setId(Double id) {
        this.id = id;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getTeamsEmail() {
        return teamsEmail;
    }

    public void setTeamsEmail(String teamsEmail) {
        this.teamsEmail = teamsEmail;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
