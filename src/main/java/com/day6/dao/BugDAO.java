package com.day6.dao;

import com.day6.models.Bug;
import com.day6.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BugDAO {

    // Insert Bug
    public void insertBug(Bug bug) {

        String query =
                "INSERT INTO bugs(title,severity,assigned_to,status) " +
                "VALUES(?,?,?,?)";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getSeverity().toString());
            ps.setString(
                    3,
                    bug.getAssignedTo().getUserName()
            );

            ps.setString(4, "Open");

            ps.executeUpdate();

            System.out.println("Bug inserted successfully.");

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Get All Bugs
    public List<String> getAllBugs() {

        List<String> bugs = new ArrayList<>();

        String query = "SELECT * FROM bugs";

        try (
                Connection con = DBUtil.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query)
        ) {

            while (rs.next()) {

                String bug =
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("severity") + " | " +
                        rs.getString("assigned_to") + " | " +
                        rs.getString("status");

                bugs.add(bug);
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }

        return bugs;
    }

    // Update Bug Status
    public void updateStatus(int id, String newStatus) {

        String query =
                "UPDATE bugs SET status=? WHERE id=?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, newStatus);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug status updated.");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Delete Bug
    public void deleteBug(int id) {

        String query =
                "DELETE FROM bugs WHERE id=?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted successfully.");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
