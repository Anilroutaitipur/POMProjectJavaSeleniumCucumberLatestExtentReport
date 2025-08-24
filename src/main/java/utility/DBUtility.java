package utility;

import java.sql.*;

public class DBUtility {

    private static final String JDBC_URL = ConfigPropertiesReader.getProperty("JDBC_URL"); // Replace with your DB host, port & name
    private static final String USER = ConfigPropertiesReader.getProperty("USER");   // replace with your username
    private static final String PASSWORD = ConfigPropertiesReader.getProperty("PASSWORD"); // replace with your password

    private static Connection connection;

    // Get DB connection
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
                System.out.println("✅ Connected to MySQL database.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }

    // Execute SELECT query and print results
    public static void executeQuery(String query) {
        try (Statement stmt = getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(meta.getColumnName(i) + "=" + rs.getString(i) + "  ");
                }
                System.out.println();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Close DB connection
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✅ Connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
