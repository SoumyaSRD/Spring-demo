package com.spring.jpa.student.model;

public class StudentModel {

    private Long id;
    private String name;
    private String email;
    private boolean active;

    public StudentModel(Long id, String name, String email, boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.active = active;
    }

    // ===== Business behavior =====

    public void deactivate() {
        if (!active) {
            throw new IllegalStateException("Student already inactive");
        }
        this.active = false;
    }

    public void changeEmail(String newEmail) {
        if (newEmail == null || newEmail.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        this.email = newEmail;
    }

    public void changeName(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = newName;
    }

    // ===== Getters only =====
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

}
