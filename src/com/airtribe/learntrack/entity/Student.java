package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String batch;
    private boolean active;

    // Default constructor
    public Student() {
        super(); // Call to the superclass constructor i.e., Person()
    }

    // Parameterized constructor
    public Student(int id, String firstName, String lastName, String email, String batch, boolean active) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }

    // Constructor overloading (without email)
    public Student(int id, String firstName, String lastName, String batch, boolean active) {
        super(id, firstName, lastName, "N?A"); // default email
        this.batch = batch;
        this.active = active;
    }

    // Getters and Setters

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Method overriding (polymorphism)
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Batch: " + batch + "]";
    }
}
