<%@ page import="model.Patient" %>

<%
Patient p = (Patient) request.getAttribute("patient");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patient Details</title>
</head>

<body>

<h1>Patient Details</h1>

<p>Patient ID: <%= p.getPatientId() %></p>
<p>Name: <%= p.getName() %></p>
<p>Age: <%= p.getAge() %></p>
<p>Illness: <%= p.getIllness() %></p>

</body>
</html>