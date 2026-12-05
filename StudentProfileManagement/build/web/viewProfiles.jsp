
<%@page import="java.util.List"%>
<%@page import="com.studentprofile.model.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>View Student Profiles</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <h1>All Student Profiles</h1>

    <form action="ProfileServlet" method="GET">

        <input type="hidden" name="action"
               value="search">

        <input type="text" name="keyword"
               placeholder="Search Student ID or Name"
               value="<%= request.getAttribute("keyword") == null
                   ? "" : request.getAttribute("keyword") %>">

        <button type="submit">Search</button>

    </form>

    <br>

    <table>

        <tr>
            <th>Student ID</th>
            <th>Name</th>
            <th>Programme</th>
            <th>Email</th>
            <th>Hobbies</th>
            <th>Introduction</th>
        </tr>

        <%
            List<ProfileBean> profiles =
                (List<ProfileBean>) request.getAttribute("profiles");

            if (profiles != null && !profiles.isEmpty()) {

                for (ProfileBean p : profiles) {
        %>

        <tr>
            <td><%= p.getStudentID() %></td>
            <td><%= p.getName() %></td>
            <td><%= p.getProgramme() %></td>
            <td><%= p.getEmail() %></td>
            <td><%= p.getHobbies() %></td>
            <td><%= p.getIntroduction() %></td>
        </tr>

        <%
                }

            } else {
        %>

        <tr>
            <td colspan="6">No student profiles found.</td>
        </tr>

        <%
            }
        %>

    </table>

    <br>

    <a href="ProfileServlet">Show All Profiles</a>

    <br><br>

    <a href="index.jsp">Back to Main Page</a>

</div>

</body>
</html>
