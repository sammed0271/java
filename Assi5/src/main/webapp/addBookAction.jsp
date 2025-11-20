<%@ page import="java.sql.*" %>
<%@ include file="db.jsp" %>

<%
    String title = request.getParameter("title");
    String author = request.getParameter("author");
    String isbn = request.getParameter("isbn");
    int year = Integer.parseInt(request.getParameter("year"));

    
    PreparedStatement ps = null;
    String msg = "";

    try {
        

        ps = con.prepareStatement("INSERT INTO books(title, author, isbn, publicationYear) VALUES(?,?,?,?)");
        ps.setString(1, title);
        ps.setString(2, author);
        ps.setString(3, isbn);
        ps.setInt(4, year);

        ps.executeUpdate();
        msg = "Book successfully added!";
    } catch (Exception e) {
        msg = "Error: " + e.getMessage();
    }
%>

<!DOCTYPE html>
<html>
<body>
<h2><%= msg %></h2>
<a href="addBook.jsp">Add Another Book</a><br>
<a href="searchBook.jsp">Search Books</a>
</body>
</html>
