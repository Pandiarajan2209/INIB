<%@ page language="java" %>

<html>
<head>

<title>Exam Result</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

<h1>Exam Submitted Successfully</h1>

<h2>
Your Score:
<%= request.getAttribute("score") %>
</h2>

<a href="login.html">Go Back</a>

</body>
</html>