package com.airtribe.learntrack.entity;

public class Trainer extends Person {
    private String specialization;

    // Constructor using super
    public Trainer(int id, String firstName, String lastName, String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
    }

    // Getter and Setter
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    // Overriding getDisplayName
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Trainer: " + specialization + "]";
    }
}
