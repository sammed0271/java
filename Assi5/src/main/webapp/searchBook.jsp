<%@ page import="java.sql.*" %>
<%@ include file="db.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <title>Search Book</title>
    <style>
        body { font-family: Arial; background:#f7f7f7; }
        .container {
            width: 50%; margin: 40px auto; padding: 20px;
            background: white; border-radius: 8px; box-shadow: 0 0 10px #ccc;
        }
        input { width: 100%; padding: 10px; margin-top: 10px; }
        table {
            width: 100%; border-collapse: collapse; margin-top: 20px;
        }
        th, td { padding: 10px; border: 1px solid #ccc; }
        th { background: #eee; }
    </style>
</head>

<body>

<div class="container">
    <h2>Search Books</h2>

    <form method="get" action="searchBook.jsp">
        <input type="text" name="keyword" placeholder="Enter Title / Author / ISBN" required>
    </form>

<%
    String keyword = request.getParameter("keyword");

    if (keyword != null) {
        
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            

            String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ? OR isbn LIKE ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");

            rs = ps.executeQuery();

            boolean found = false;
%>

<table>
    <tr>
        <th>ID</th><th>Title</th><th>Author</th><th>ISBN</th><th>Year</th>
    </tr>

<%
            while (rs.next()) {
                found = true;
%>

<tr>
    <td><%= rs.getInt("id") %></td>
    <td><%= rs.getString("title") %></td>
    <td><%= rs.getString("author") %></td>
    <td><%= rs.getString("isbn") %></td>
    <td><%= rs.getInt("publicationYear") %></td>
</tr>

<%
            } // end while

            if (!found) {
%>
        <p>No books found matching your search.</p>
<%
            }

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    } // end if
%>

</table>

</div>

</body>
</html>
