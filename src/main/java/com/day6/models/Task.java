package com.day6.models;

public class Task extends Issue{
    private int estimatedHours;

    public Task(int id, String title, User assignedTo, int estimatedHours) {
        super(id, title, assignedTo);
        this.estimatedHours = estimatedHours;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    @Override
    public String getType() {
        return "Task";
    }

    @Override
    public void displayDetails() {  
        System.out.println("Issue Type     : " + getType());
        System.out.println("ID             : " + getId());
        System.out.println("Title          : " + getTitle());
        System.out.println("Assigned To    : " + getAssignedTo().getUserName());
        System.out.println("Estimated Hours: " + getEstimatedHours());
        System.out.println("-------------------------");
    }
}
