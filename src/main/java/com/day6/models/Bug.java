package com.day6.models;

public class Bug extends Issue{
    public enum Severity {
        LOW,
        MEDIUM,
        HIGH    
    }

    private Severity severity;
    
    public Bug(int id, String title, User assignedTo, Severity severity) {
        super(id, title, assignedTo);
        this.severity = severity;
    }

    public String getSeverity() {
        return severity.toString();
    }

    @Override
    public String getType() {
        return "Bug";
    }


    @Override
    public void displayDetails() {
        System.out.println("Issue Type : " + getType());
        System.out.println("ID         : " + getId());
        System.out.println("Title      : " + getTitle());
        System.out.println("Assigned To: " + getAssignedTo().getUserName());
        System.out.println("Severity   : " + getSeverity());
        System.out.println("-------------------------");
    }
}
