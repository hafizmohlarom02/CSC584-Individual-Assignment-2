package com.studentprofile.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String URL =
        "jdbc:derby://localhost:1527/StudentProfilesDB";

    private static final String USER = "app";
    private static final String PASSWORD = "app";

    public static Connection getConnection()
            throws SQLException {

        try {
            Class.forName(
                "org.apache.derby.jdbc.ClientDriver"
            );
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "Derby JDBC Driver not found.", e
            );
        }

        Connection con = DriverManager.getConnection(
            URL, USER, PASSWORD
        );

        try (Statement stmt = con.createStatement()) {

            stmt.executeUpdate(
                "CREATE TABLE APP.PROFILE ("
                + "studentID VARCHAR(50) PRIMARY KEY, "
                + "name VARCHAR(100), "
                + "programme VARCHAR(100), "
                + "email VARCHAR(150), "
                + "hobbies VARCHAR(500), "
                + "introduction VARCHAR(2000))"
            );

            System.out.println(
                "PROFILE table created successfully!"
            );

        } catch (SQLException e) {

            if (!"X0Y32".equals(e.getSQLState())) {
                con.close();
                throw e;
            }
        }

        return con;
    }
}