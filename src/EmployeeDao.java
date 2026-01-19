import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeDao {

    
    public int registerEmployee(Employee employee) throws ClassNotFoundException {
        
        String INSERT_EMPLOYEE_SQL = "INSERT INTO employee" +
                " (id, first_name, last_name, username, password, address, contact) VALUES (?, ?, ?, ?, ?, ?, ?);";

        int result = 0;

        // Load MySQL JDBC driver (You need to import the MySQL connector jar)
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Database connection parameters
        String url = "jdbc:mysql://localhost:3306/employee";
        String username = "root";
        String password = "abc123";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             // Create a prepared statement to execute the SQL query
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_EMPLOYEE_SQL)) {

            // Set parameters for the prepared statement
            preparedStatement.setInt(1, employee.getId());
            preparedStatement.setString(2, employee.getFirstName());
            preparedStatement.setString(3, employee.getLastName());
            preparedStatement.setString(4, employee.getUsername());
            preparedStatement.setString(5, employee.getPassword());
            preparedStatement.setString(6, employee.getAddress());
            preparedStatement.setString(7, employee.getContact());

            // Execute the query and get the result
            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            // Handle SQL exceptions
            printSQLException(e);
        }

        // Return the result of the operation
        return result;
    }

    // Helper method to print SQL exceptions
    private void printSQLException(SQLException ex) {
        for (Throwable e: ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
