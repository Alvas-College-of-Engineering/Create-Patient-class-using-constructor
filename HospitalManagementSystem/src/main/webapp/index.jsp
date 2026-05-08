<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hospital Management System</title>
</head>

<body>

<h1>Hospital Management System</h1>

<form action="PatientServlet" method="post">

    Patient ID:
    <input type="text" name="patientId"><br><br>

    Name:
    <input type="text" name="name"><br><br>

    Age:
    <input type="text" name="age"><br><br>

    Illness:
    <input type="text" name="illness"><br><br>

    <input type="submit" value="Submit">

</form>

</body>
</html>