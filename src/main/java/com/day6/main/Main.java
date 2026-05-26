package com.day6.main;

import com.day6.dao.BugDAO;
import com.day6.exceptions.EmptyTitleException;
import com.day6.exceptions.InvalidSeverityException;
import com.day6.models.*;
import com.day6.services.IssueService;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Error Logger
    public static void logError(Exception e) {

        try (
                FileWriter fw =
                        new FileWriter("error.log", true)
        ) {

            fw.write(e.getMessage() + "\n");

        } catch (IOException ex) {

            System.out.println("Log file error.");
        }
    }

    public static void main(String[] args) {

        IssueService service = new IssueService();
        BugDAO dao = new BugDAO();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter choice: ");

            switch (choice) {
                case 1:
                    addBug(scanner, service, dao);
                    break;

                case 2:
                    addTask(scanner, service);
                    break;

                case 3:
                    System.out.println("\nAll Issues:");
                    service.displayAllIssues();

                    System.out.println("Database Bugs:");
                    List<String> bugs = dao.getAllBugs();

                    if (bugs.isEmpty()) {
                        System.out.println("No database bugs found.");
                    } else {
                        for (String bug : bugs) {
                            System.out.println(bug);
                        }
                    }
                    break;

                case 4:
                    int updateId = readInt(scanner, "Enter Bug ID: ");
                    String newStatus = readLine(scanner, "Enter New Status: ");
                    dao.updateStatus(updateId, newStatus);
                    break;

                case 5:
                    int deleteId = readInt(scanner, "Enter Bug ID to Delete: ");
                    dao.deleteBug(deleteId);
                    break;

                case 6:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }
        }

        scanner.close();
    }

    private static void addBug(
            Scanner scanner,
            IssueService service,
            BugDAO dao
    ) {
        try {
            int bugId = readInt(scanner, "Enter Bug ID: ");
            String title = readLine(scanner, "Enter Title: ");
            String severityInput =
                    readLine(scanner, "Enter Severity (LOW/MEDIUM/HIGH): ");
            Bug.Severity severity =
                    Bug.Severity.valueOf(severityInput.toUpperCase());
            User user = readUser(scanner);

            Bug bug =
                    new Bug(
                            bugId,
                            title,
                            user,
                            severity
                    );

            service.addIssue(bug);
            dao.insertBug(bug);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid severity entered.");
            logError(e);
        } catch (
                InvalidSeverityException |
                EmptyTitleException e
        ) {
            System.out.println("Custom Exception: " + e.getMessage());
            logError(e);
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
            logError(e);
        }
    }

    private static void addTask(Scanner scanner, IssueService service) {
        try {
            int taskId = readInt(scanner, "Enter Task ID: ");
            String title = readLine(scanner, "Enter Task Title: ");
            int estimatedHours = readInt(scanner, "Enter Estimated Hours: ");
            User user = readUser(scanner);

            Task task =
                    new Task(
                            taskId,
                            title,
                            user,
                            estimatedHours
                    );

            service.addIssue(task);
            System.out.println("Task Added.");
        } catch (
                InvalidSeverityException |
                EmptyTitleException e
        ) {
            System.out.println("Custom Exception: " + e.getMessage());
            logError(e);
        }
    }

    private static User readUser(Scanner scanner) {
        int userId = readInt(scanner, "Enter User ID: ");
        String userName = readLine(scanner, "Enter Username: ");
        String email = readLine(scanner, "Enter Email: ");

        return new User(
                userId,
                userName,
                email
        );
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Bug Tracker Menu =====");
        System.out.println("1. Add Bug");
        System.out.println("2. Add Task");
        System.out.println("3. View All Issues");
        System.out.println("4. Update Bug Status");
        System.out.println("5. Delete Bug");
        System.out.println("6. Exit");
    }
}
