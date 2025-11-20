<%@ include file="db.jsp" %>

<%
    String roll = request.getParameter("roll");
    PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE RollNumber=?");
    ps.setString(1, roll);
    ResultSet rs = ps.executeQuery();

    boolean found = rs.next();
%>

<!DOCTYPE html>
<html>
<head>
<title>Update Student</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #eef2f3;
    display: flex;
    justify-content: center;
    align-items: center;
    padding: 40px;
}
.container{
    background:white;
    padding:25px;
    width:420px;
    border-radius:10px;
    box-shadow:0 0 15px rgba(0,0,0,0.1);
}
.text-center {
    text-align: center;
}

.link {
    color: #007bff;
    text-decoration: none;
    font-size: 16px;
}
.link:hover {
    text-decoration: underline;
}
h2{text-align:center;color:#333;}
label{font-weight:bold;margin-top:10px;display:block;}
input[type=text]{width:80%;padding:12px;margin-top:5px;border-radius:5px;border:1px solid #aaa;}
input[readonly]{background:#f2f2f2;}
button{
    width:100%;padding:12px;margin-top:20px;
    background:#28a745;color:white;border:none;border-radius:5px;
}
button:hover{background:#1e7e34;}
.message { text-align:center; font-size:18px; }
a{text-decoration:none;color:#007bff;}
</style>

</head>
<body>

<div class="container">

<%
    if(!found) {
%>

<h2 style="color:red;">Data Not Found</h2>
<p class="message">No student found with Roll Number: <%= roll %></p>
<br>
<div class="text-center">
    <a href="searchStudent.jsp" class="link">Try Again</a>
</div>


<%
    } else {
%>

<h2>Update Student Information</h2>

<form action="updateStudent.jsp" method="post">

    <label>Roll Number</label>
    <input type="text" name="roll" value="<%= rs.getString("RollNumber") %>" readonly>

    <label>First Name</label>
    <input type="text" name="fname" value="<%= rs.getString("FirstName") %>"required>

    <label>Last Name</label>
    <input type="text" name="lname" value="<%= rs.getString("LastName") %>" required>

    <label>Gender</label>
    <input type="text" name="gender" value="<%= rs.getString("Gender") %>" required>

    <label>Mobile Number</label>
    <input type="text" name="mobile" value="<%= rs.getString("MobileNumber") %>" required>

    <label>Academic Year</label>
    <input type="text" name="academic" value="<%= rs.getString("AcademicYear") %>" required>

    <button type="submit">Update Student</button>

</form>

<%
    }
%>

</div>

</body>
</html>
