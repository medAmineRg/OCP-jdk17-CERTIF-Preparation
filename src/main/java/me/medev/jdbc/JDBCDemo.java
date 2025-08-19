package me.medev.jdbc;

import java.sql.*;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Demonstrates JDBC operations including:
 * - Connection management
 * - Basic statements
 * - Prepared statements
 * - Callable statements
 * - Result set processing
 * - Transaction control
 */
public class JDBCDemo {
    private static final Logger LOGGER = Logger.getLogger(JDBCDemo.class.getName());
    private static final String DB_URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASS = "";

    /**
     * Sets up the database with sample tables and data
     */
    private static void setupDatabase(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            // Create tables
            stmt.execute("""
                CREATE TABLE employees (
                    id INT PRIMARY KEY AUTO_INCREMENT,
                    name VARCHAR(100),
                    salary DECIMAL(10,2)
                )""");
            
            stmt.execute("""
                CREATE TABLE departments (
                    id INT PRIMARY KEY AUTO_INCREMENT,
                    name VARCHAR(50)
                )""");
            
            stmt.execute("""
                CREATE PROCEDURE update_salary(IN emp_id INT, IN new_salary DECIMAL)
                AS
                BEGIN ATOMIC
                    UPDATE employees SET salary = new_salary WHERE id = emp_id;
                END""");
            
            // Insert sample data
            stmt.execute("""
                INSERT INTO departments (name) VALUES
                ('IT'), ('HR'), ('Finance')""");
        }
    }

    /**
     * Demonstrates basic Statement usage
     */
    private static void demonstrateBasicStatement(Connection conn) throws SQLException {
        LOGGER.info("=== Basic Statement Demo ===");
        
        try (Statement stmt = conn.createStatement()) {
            // INSERT with Statement
            int rowsAffected = stmt.executeUpdate("""
                INSERT INTO employees (name, salary) VALUES
                ('John Doe', 75000),
                ('Jane Smith', 82000)""");
            LOGGER.info(() -> "Inserted " + rowsAffected + " employees");
            
            // SELECT with Statement
            try (ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM employees ORDER BY salary DESC")) {
                while (rs.next()) {
                    LOGGER.info(() -> String.format("Employee: %s, Salary: %.2f",
                        rs.getString("name"),
                        rs.getDouble("salary")));
                }
            }
        }
    }

    /**
     * Demonstrates PreparedStatement usage for safer and more efficient queries
     */
    private static void demonstratePreparedStatement(Connection conn) throws SQLException {
        LOGGER.info("\n=== Prepared Statement Demo ===");
        
        // INSERT with PreparedStatement
        String insertSQL = "INSERT INTO employees (name, salary) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
            // First employee
            pstmt.setString(1, "Bob Wilson");
            pstmt.setDouble(2, 65000.00);
            pstmt.addBatch();
            
            // Second employee
            pstmt.setString(1, "Alice Brown");
            pstmt.setDouble(2, 71000.00);
            pstmt.addBatch();
            
            int[] results = pstmt.executeBatch();
            LOGGER.info(() -> "Batch insert results: " + results.length + " rows");
        }
        
        // SELECT with PreparedStatement
        String selectSQL = "SELECT * FROM employees WHERE salary > ?";
        try (PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {
            pstmt.setDouble(1, 70000.00);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    LOGGER.info(() -> String.format("High earner: %s, Salary: %.2f",
                        rs.getString("name"),
                        rs.getDouble("salary")));
                }
            }
        }
    }

    /**
     * Demonstrates CallableStatement usage for stored procedures
     */
    private static void demonstrateCallableStatement(Connection conn) throws SQLException {
        LOGGER.info("\n=== Callable Statement Demo ===");
        
        // Call stored procedure
        String callSQL = "{CALL update_salary(?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(callSQL)) {
            // Update John Doe's salary
            cstmt.setInt(1, 1); // first employee
            cstmt.setDouble(2, 80000.00);
            cstmt.execute();
            LOGGER.info("Updated salary using stored procedure");
            
            // Verify the update
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(
                     "SELECT * FROM employees WHERE id = 1")) {
                if (rs.next()) {
                    LOGGER.info(() -> String.format("Updated salary for %s: %.2f",
                        rs.getString("name"),
                        rs.getDouble("salary")));
                }
            }
        }
    }

    /**
     * Demonstrates transaction control
     */
    private static void demonstrateTransactions(Connection conn) throws SQLException {
        LOGGER.info("\n=== Transaction Control Demo ===");
        
        // Save the current auto-commit state
        boolean autoCommit = conn.getAutoCommit();
        conn.setAutoCommit(false); // Start transaction mode
        
        try {
            // First update
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(
                    "UPDATE employees SET salary = salary * 1.1 WHERE id = 1");
            }
            
            // Second update - this one will fail
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(
                    "UPDATE employees_nonexistent SET salary = salary * 1.1");
            }
            
            conn.commit();
            LOGGER.info("Transaction committed successfully");
        } catch (SQLException e) {
            LOGGER.warning("Transaction failed, rolling back...");
            conn.rollback();
        } finally {
            // Restore the auto-commit state
            conn.setAutoCommit(autoCommit);
        }
    }

    /**
     * Demonstrates advanced ResultSet features
     */
    private static void demonstrateAdvancedResultSet(Connection conn) throws SQLException {
        LOGGER.info("\n=== Advanced ResultSet Demo ===");
        
        try (Statement stmt = conn.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_UPDATABLE)) {
            
            try (ResultSet rs = stmt.executeQuery("SELECT * FROM employees")) {
                // Move to last record and get row count
                rs.last();
                int rowCount = rs.getRow();
                LOGGER.info(() -> "Total employees: " + rowCount);
                
                // Move back to first record
                rs.beforeFirst();
                
                // Update a record through ResultSet
                while (rs.next()) {
                    if ("Jane Smith".equals(rs.getString("name"))) {
                        rs.updateDouble("salary", 85000.00);
                        rs.updateRow();
                        LOGGER.info("Updated Jane's salary through ResultSet");
                    }
                }
                
                // Insert a new record through ResultSet
                rs.moveToInsertRow();
                rs.updateString("name", "Charlie Davis");
                rs.updateDouble("salary", 68000.00);
                rs.insertRow();
                LOGGER.info("Inserted new employee through ResultSet");
            }
        }
    }

    public static void demonstrateAll() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            LOGGER.info("Connected to database");
            
            setupDatabase(conn);
            demonstrateBasicStatement(conn);
            demonstratePreparedStatement(conn);
            demonstrateCallableStatement(conn);
            demonstrateTransactions(conn);
            demonstrateAdvancedResultSet(conn);
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database error occurred", e);
        }
    }
}
