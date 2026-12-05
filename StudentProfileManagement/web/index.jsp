
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Profile Management</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f5f9;
            padding: 30px;
        }

        .container {
            max-width: 700px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
        }

        h1 {
            text-align: center;
            color: #263b63;
        }

        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }

        input, textarea {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            box-sizing: border-box;
        }

        button {
            background: #263b63;
            color: white;
            padding: 12px 20px;
            margin-top: 20px;
            border: none;
            cursor: pointer;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Student Profile Management System</h1>

    <h2>Add New Student Profile</h2>

    <form action="ProfileServlet" method="POST">

        <label>Student ID</label>
        <input type="text" name="studentID"
               maxlength="20" required>

        <label>Full Name</label>
        <input type="text" name="name"
               maxlength="100" required>

        <label>Programme</label>
        <input type="text" name="programme">

        <label>Email</label>
        <input type="email" name="email">

        <label>Hobbies</label>
        <input type="text" name="hobbies">

        <label>Introduction</label>
        <textarea name="introduction"
                  maxlength="500"></textarea>

        <button type="submit">Save Profile</button>

    </form>

    <br>

    <a href="ProfileServlet">View All Profiles</a>

</div>

</body>
</html>
