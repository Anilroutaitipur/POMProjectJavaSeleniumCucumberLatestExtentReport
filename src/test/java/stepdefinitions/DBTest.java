package stepdefinitions;

import utility.DBUtility;

public class DBTest {

    public static void main(String[] args) {
        // Example query: fetch users from saucedemo test db (assume users table exists)
        String query = "SELECT Eid, Employee_name FROM Employee LIMIT 2";

        DBUtility.getConnection();
        DBUtility.executeQuery(query);
        DBUtility.closeConnection();
    }
}
