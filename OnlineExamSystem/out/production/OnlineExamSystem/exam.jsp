<%@ page import="java.sql.*" %>
<%@ page import="com.exam.dao.DBConnection"
%>

<html>
<head>
    <title>Online Exam</title>
</head>
<body>

<h2>Online Examination</h2>

<h3 id="timer">60</h3>

<script>

let time = 60;

setInterval(() => {

document.getElementById("timer").innerHTML =
"Time Left: " + time;

time--;

if(time < 0) {

document.forms[0].submit();

}

}, 1000);

</script>

<form action="submitExam" method="post">

<%
try {

    Connection conn = DBConnection.getConnection();

    String sql = "SELECT * FROM questions";

    PreparedStatement ps = conn.prepareStatement(sql);

    ResultSet rs = ps.executeQuery();

    while(rs.next()) {

%>

<p>
<b><%= rs.getString("question") %></b>
</p>

<input type="radio"
name="q<%= rs.getInt("id") %>"
value="<%= rs.getString("option1") %>">
<%= rs.getString("option1") %>

<br>

<input type="radio"
name="q<%= rs.getInt("id") %>"
value="<%= rs.getString("option2") %>">
<%= rs.getString("option2") %>

<br>

<input type="radio"
name="q<%= rs.getInt("id") %>"
value="<%= rs.getString("option3") %>">
<%= rs.getString("option3") %>

<br>

<input type="radio"
name="q<%= rs.getInt("id") %>"
value="<%= rs.getString("option4") %>">
<%= rs.getString("option4") %>

<br><br>

<%
    }

} catch(Exception e) {
    e.printStackTrace();
}
%>

<input type="submit" value="Submit Exam">

</form>

</body>
</html>