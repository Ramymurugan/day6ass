package com.day6.models;

public abstract class Issue {
    private int id;
    private String title;
    private User assignedTo;

    public Issue(int id, String title, User assignedTo) {
        this.id = id;
        this.title = title;
        this.assignedTo = assignedTo;
    }
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public abstract String getType();
    public abstract void displayDetails();

    
}
