<%@ page import="java.sql.*" %>
<%@ page import="com.exam.dao.DBConnection" %>

<html>
<head>

<title>View Results</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

<h1>Student Results</h1>

<table border="1" align="center" cellpadding="10">

<tr>

<th>ID</th>
<th>User ID</th>
<th>Score</th>

</tr>

<%

try {

Connection conn =
DBConnection.getConnection();

String sql = "SELECT * FROM results";

PreparedStatement ps =
conn.prepareStatement(sql);

ResultSet rs = ps.executeQuery();

while(rs.next()) {

%>

<tr>

<td><%= rs.getInt("id") %></td>

<td><%= rs.getInt("user_id") %></td>

<td><%= rs.getInt("score") %></td>

</tr>

<%

}

} catch(Exception e) {

e.printStackTrace();

}

%>

</table>

</body>
</html>