
package com.studentprofile.dao;

import com.studentprofile.model.ProfileBean;
import com.studentprofile.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    // INSERT PROFILE
    public boolean insertProfile(ProfileBean p)
            throws SQLException {

        String sql = "INSERT INTO Profile "
                + "(studentID, name, programme, email, "
                + "hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getStudentID());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgramme());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntroduction());

            return ps.executeUpdate() > 0;
        }
    }

    // VIEW ALL PROFILES
    public List<ProfileBean> getAllProfiles()
            throws SQLException {

        List<ProfileBean> list = new ArrayList<>();

        String sql = "SELECT * FROM Profile ORDER BY studentID";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ProfileBean p = new ProfileBean();

                p.setStudentID(rs.getString("studentID"));
                p.setName(rs.getString("name"));
                p.setProgramme(rs.getString("programme"));
                p.setEmail(rs.getString("email"));
                p.setHobbies(rs.getString("hobbies"));
                p.setIntroduction(
                    rs.getString("introduction")
                );

                list.add(p);
            }
        }

        return list;
    }

    // SEARCH BY STUDENT ID OR NAME
    public List<ProfileBean> searchProfiles(String keyword)
            throws SQLException {

        List<ProfileBean> list = new ArrayList<>();

        String sql = "SELECT * FROM Profile "
                + "WHERE LOWER(studentID) LIKE ? "
                + "OR LOWER(name) LIKE ? "
                + "ORDER BY studentID";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword.toLowerCase() + "%";

            ps.setString(1, search);
            ps.setString(2, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ProfileBean p = new ProfileBean();

                    p.setStudentID(rs.getString("studentID"));
                    p.setName(rs.getString("name"));
                    p.setProgramme(rs.getString("programme"));
                    p.setEmail(rs.getString("email"));
                    p.setHobbies(rs.getString("hobbies"));
                    p.setIntroduction(
                        rs.getString("introduction")
                    );

                    list.add(p);
                }
            }
        }

        return list;
    }
}
