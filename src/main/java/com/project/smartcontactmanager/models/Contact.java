package com.project.smartcontactmanager.models;

import jakarta.persistence.*;

@Entity
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int contactId;
    private String contactName;
    private String secondName;
    private  String profession;
    private String email;
    private String contactNumber;
    private String imageUri;
    @Column(length = 1000)
    private String description;

    @ManyToOne
    private User user;

    public Contact() {
    }

    public Contact(int contactId, String contactName, String secondName, String profession, String email, String contactNumber, String imageUri, String description, User user) {
        this.contactId = contactId;
        this.contactName = contactName;
        this.secondName = secondName;
        this.profession = profession;
        this.email = email;
        this.contactNumber = contactNumber;
        this.imageUri = imageUri;
        this.description = description;
        this.user = user;
    }

    public int getContactId() {
        return contactId;
    }

    public void setContactId(int contactId) {
        this.contactId = contactId;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getImageUri() {
        return imageUri;
    }

    public void setImageUri(String imageUri) {
        this.imageUri = imageUri;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

