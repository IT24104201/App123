package student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static java.lang.System.out;

class MyJDBC {
    public static void main(String[] args) {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=StudentInformation;encrypt=false;";
        String user = "sa";
        String password = "your_password";

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connection successful!");

            // Insert Operation
            String sqlInsert = "INSERT INTO Student (ID, Name, Age, GPA, Address) VALUES (?,?,?,?,?)";
            try (PreparedStatement stmtInsert = conn.prepareStatement(sqlInsert)) {
                stmtInsert.setInt(1, 1);
                stmtInsert.setString(2, "John Doe");
                stmtInsert.setInt(3, 20);
                stmtInsert.setDouble(4, 3.5);
                stmtInsert.setString(5, "123 Main St");
                int rowsAffectedInsert = stmtInsert.executeUpdate();
                System.out.println(rowsAffectedInsert + " row(s) inserted.");
            }

            // Update Operation
            String sqlUpdate = "UPDATE Student SET Name=?, Age=?, GPA=?, Address=? WHERE ID=?";
            try (PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate)) {
                stmtUpdate.setString(1, "Jane Doe");
                stmtUpdate.setInt(2, 21);
                stmtUpdate.setDouble(3, 3.8);
                stmtUpdate.setString(4, "456 Oak Ave");
                stmtUpdate.setInt(5, 1);
                int rowsAffectedUpdate = stmtUpdate.executeUpdate();
                System.out.println(rowsAffectedUpdate + " row(s) updated.");
            }

            // Delete Operation
            String sqlDelete = "DELETE FROM Student WHERE ID=?";
            try (PreparedStatement stmtDelete = conn.prepareStatement(sqlDelete)) {
                stmtDelete.setInt(1, 1);
                int rowsAffectedDelete = stmtDelete.executeUpdate();
                System.out.println(rowsAffectedDelete + " row(s) deleted.");
            }

            // Query Operation
            String sqlSelect = "SELECT ID, Name, Age, GPA, Address FROM Student";
            try (Statement statement = conn.createStatement();
                 ResultSet resultSet = statement.executeQuery(sqlSelect)) {
                while (resultSet.next()) {
                    out.println("ID: " + resultSet.getInt("ID"));
                    out.println("Name: " + resultSet.getString("Name"));
                    out.println("Age: " + resultSet.getInt("Age"));
                    out.println("GPA: " + resultSet.getDouble("GPA"));
                    out.println("Address: " + resultSet.getString("Address"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}