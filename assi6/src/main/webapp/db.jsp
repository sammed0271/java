<%@ page import="java.sql.*" %>
<%
    String url = "jdbc:mysql://localhost:3306/student";
    String username = "root";
    String password = "root";

    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(url, username, password);
%>
