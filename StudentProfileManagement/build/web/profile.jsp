
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Profile Saved</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <h1>Profile Successfully Saved!</h1>

    <h2>Student Information</h2>

    <p>
        <strong>Student ID:</strong>
        ${profile.studentID}
    </p>

    <p>
        <strong>Name:</strong>
        ${profile.name}
    </p>

    <p>
        <strong>Programme:</strong>
        ${profile.programme}
    </p>

    <p>
        <strong>Email:</strong>
        ${profile.email}
    </p>

    <p>
        <strong>Hobbies:</strong>
        ${profile.hobbies}
    </p>

    <p>
        <strong>Introduction:</strong>
        ${profile.introduction}
    </p>

    <a href="index.jsp">Add Another Profile</a>

    <br><br>

    <a href="ProfileServlet">View All Profiles</a>

</div>

</body>
</html>
