package test;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import util.jdbc.JdbcConnection;

/**
 * HrmsJoinQueries
 *
 * Runs the two required multi-table JOIN queries for Milestone 4.
 *
 * Actor: HR Manager
 *
 * Action 1 - "View Employee Department and Location"
 *   An HR Manager needs to see which department and office location each
 *   employee is assigned to.
 *   Tables joined: Employee JOIN Department JOIN Location
 *
 * Action 2 - "View Employee Job Role Assignments"
 *   An HR Manager reviews the job title and salary grade assigned to each
 *   employee across the organisation.
 *   Tables joined: Employee JOIN JobRole
 *
 * Modifications:
 *   05/2026 - rskhurana - Created for HRMS Milestone 4
 */
public class HrmsJoinQueries {

    public static void main(String[] args) {
        System.out.println("=== HRMS Milestone 4 - JOIN Queries ===\n");

        Properties queries = new Properties();
        try {
            queries.load(HrmsJoinQueries.class.getClassLoader()
                    .getResourceAsStream("hr/sql/sql.properties"));
        } catch (IOException io) {
            System.out.println("Failed to load sql.properties: " + io);
            return;
        }

        Connection conn = JdbcConnection.getConnection();
        if (conn == null) {
            System.out.println("Could not obtain database connection. Exiting.");
            return;
        }

        // ----------------------------------------------------------------
        // JOIN QUERY 1: Employee + Department + Location
        // ----------------------------------------------------------------
        System.out.println("--- JOIN Query 1: Employee -> Department -> Location ---");
        System.out.println("Actor Action: HR Manager reviews employee department and office location assignments.\n");
        System.out.println("SQL:");
        System.out.println("  SELECT e.EmployeeID, e.FirstName, e.LastName, e.EmploymentStatus,");
        System.out.println("         d.DepartmentName, l.City, l.State, l.Country");
        System.out.println("  FROM   Employee e");
        System.out.println("  JOIN   Department d ON e.DepartmentID = d.DepartmentID");
        System.out.println("  JOIN   Location   l ON e.LocationID   = l.LocationID");
        System.out.println("  ORDER  BY d.DepartmentName, e.LastName;\n");

        runQuery1(conn, queries.getProperty("JOIN_EMP_DEPT_LOCATION"));

        // ----------------------------------------------------------------
        // JOIN QUERY 2: Employee + JobRole
        // ----------------------------------------------------------------
        System.out.println("\n--- JOIN Query 2: Employee -> JobRole ---");
        System.out.println("Actor Action: HR Manager reviews job title and salary grade for each employee.\n");
        System.out.println("SQL:");
        System.out.println("  SELECT e.EmployeeID, e.FirstName, e.LastName, e.HireDate, e.EmploymentStatus,");
        System.out.println("         j.JobTitle, j.SalaryGrade");
        System.out.println("  FROM   Employee e");
        System.out.println("  JOIN   JobRole  j ON e.JobRoleID = j.JobRoleID");
        System.out.println("  ORDER  BY j.JobTitle, e.LastName;\n");

        runQuery2(conn, queries.getProperty("JOIN_EMP_JOBROLE"));

        System.out.println("\n=== JOIN Query Tests Complete ===");
    }

    private static void runQuery1(Connection conn, String sql) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            rs   = stmt.executeQuery();
            System.out.printf("%-5s %-15s %-15s %-12s %-22s %-18s %-5s %-8s%n",
                "ID", "First", "Last", "Status", "Department", "City", "ST", "Country");
            System.out.println("-".repeat(105));
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-15s %-12s %-22s %-18s %-5s %-8s%n",
                    rs.getInt   ("EmployeeID"),
                    rs.getString("FirstName"),
                    rs.getString("LastName"),
                    rs.getString("EmploymentStatus"),
                    rs.getString("DepartmentName"),
                    rs.getString("City"),
                    rs.getString("State"),
                    rs.getString("Country"));
            }
        } catch (SQLException se) {
            System.out.println("Query 1 error: " + se.getMessage());
        } finally { close(rs, stmt); }
    }

    private static void runQuery2(Connection conn, String sql) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            rs   = stmt.executeQuery();
            System.out.printf("%-5s %-15s %-15s %-12s %-12s %-28s %-12s%n",
                "ID", "First", "Last", "HireDate", "Status", "JobTitle", "SalaryGrade");
            System.out.println("-".repeat(105));
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-15s %-12s %-12s %-28s %-12s%n",
                    rs.getInt   ("EmployeeID"),
                    rs.getString("FirstName"),
                    rs.getString("LastName"),
                    rs.getString("HireDate"),
                    rs.getString("EmploymentStatus"),
                    rs.getString("JobTitle"),
                    rs.getString("SalaryGrade"));
            }
        } catch (SQLException se) {
            System.out.println("Query 2 error: " + se.getMessage());
        } finally { close(rs, stmt); }
    }

    private static void close(ResultSet rs, PreparedStatement stmt) {
        try { if (rs   != null) rs.close();   } catch (SQLException ignored) {}
        try { if (stmt != null) stmt.close(); } catch (SQLException ignored) {}
    }
}
