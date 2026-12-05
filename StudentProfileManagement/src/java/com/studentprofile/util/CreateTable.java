package com.studentprofile.util;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class CreateTable {

    public static void main(String[] args) {

        String sql = "CREATE TABLE APP.PROFILE ("
                + "studentID VARCHAR(50) PRIMARY KEY, "
                + "name VARCHAR(100), "
                + "programme VARCHAR(100), "
                + "email VARCHAR(150), "
                + "hobbies VARCHAR(500), "
                + "introduction VARCHAR(2000)"
                + ")";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate(sql);

            System.out.println(
                "PROFILE table created successfully!"
            );

        } catch (SQLException e) {

            if ("X0Y32".equals(e.getSQLState())) {

                System.out.println(
                    "PROFILE table already exists."
                );

            } else {

                e.printStackTrace();

            }
        }
    }
}