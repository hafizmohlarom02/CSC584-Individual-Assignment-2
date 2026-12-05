
package com.studentprofile.controller;

import com.studentprofile.dao.ProfileDAO;
import com.studentprofile.model.ProfileBean;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private ProfileDAO dao;

    @Override
    public void init() {
        dao = new ProfileDAO();
    }

    // RECEIVE FORM DATA AND SAVE PROFILE
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            ProfileBean profile = new ProfileBean();

            profile.setStudentID(
                request.getParameter("studentID")
            );

            profile.setName(
                request.getParameter("name")
            );

            profile.setProgramme(
                request.getParameter("programme")
            );

            profile.setEmail(
                request.getParameter("email")
            );

            profile.setHobbies(
                request.getParameter("hobbies")
            );

            profile.setIntroduction(
                request.getParameter("introduction")
            );

            boolean saved = dao.insertProfile(profile);

            if (saved) {
                request.setAttribute("profile", profile);

                request.getRequestDispatcher(
                    "profile.jsp"
                ).forward(request, response);
            }

        } catch (SQLException e) {
            throw new ServletException(
                "Unable to save profile. "
                + "Check whether Student ID already exists.",
                e
            );
        }
    }

    // VIEW ALL PROFILES AND SEARCH PROFILES
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            List<ProfileBean> profiles;

            if ("search".equals(action)) {

                String keyword = request.getParameter("keyword");

                if (keyword == null) {
                    keyword = "";
                }

                profiles = dao.searchProfiles(keyword);

                request.setAttribute("keyword", keyword);

            } else {

                profiles = dao.getAllProfiles();
            }

            request.setAttribute("profiles", profiles);

            request.getRequestDispatcher(
                "viewProfiles.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                "Unable to retrieve profiles.", e
            );
        }
    }
}
