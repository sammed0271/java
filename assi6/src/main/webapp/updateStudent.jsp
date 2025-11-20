<%@ include file="db.jsp" %>

<%
    String roll = request.getParameter("roll");
    String fname = request.getParameter("fname");
    String mobile = request.getParameter("mobile");
    String academic = request.getParameter("academic");

    PreparedStatement ps = con.prepareStatement(
        "UPDATE students SET FirstName=?, MobileNumber=?, AcademicYear=? WHERE RollNumber=?"
    );

    ps.setString(1, fname);
    ps.setString(2, mobile);
    ps.setString(3, academic);
    ps.setString(4, roll);

    int updated = ps.executeUpdate();
%>

<!DOCTYPE html>
<html>
<head>
<title>Update Status</title>
<style>
body {
    font-family: Arial;
    text-align: center;
    margin-top: 100px;
}

a {
    color: #007bff;
    text-decoration: none;
    display: inline-block;
    margin-top: 20px;
}
</style>
</head>
<body>

<%
    if(updated > 0) {
%>
        <h2 style="color:green;">Student Record Updated Successfully!</h2>
<%
    } else {
%>
        <h2 style="color:red;">Update Failed!</h2>
<%
    }
%>

<a href="searchStudent.jsp">Update Another Student</a>

</body>
</html>
