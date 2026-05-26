package com.day6.services;

import com.day6.exceptions.EmptyTitleException;
import com.day6.exceptions.InvalidSeverityException;
import com.day6.models.Issue;

import java.util.ArrayList;
import java.util.List;

public class IssueService {
    private final List<Issue> issues = new ArrayList<>();

    public void addIssue(Issue issue) throws EmptyTitleException, InvalidSeverityException {
        if (issue.getTitle() == null || issue.getTitle().trim().isEmpty()) {
            throw new EmptyTitleException("Bug title cannot be empty");
        }

        issues.add(issue);
        System.out.println("Issue added successfully!");
    }

    public void displayAllIssues() {
        if (issues.isEmpty()) {
            System.out.println("No issues found.");
            return;
        }

        for (Issue issue : issues) {
            issue.displayDetails();
            System.out.println();
        }
    }
}
