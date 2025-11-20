package assi7;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get parameters from the login form
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        if ("admin".equals(user) && "password123".equals(pass)) {
            
            HttpSession session = request.getSession();
            
            session.setAttribute("username", user);
            
            response.sendRedirect("welcome");

        } else {
            
            request.setAttribute("error", "Invalid username or password.");
            
            out.println("<p style='color:red; text-align:center;'>Invalid username or password.</p>");
            
            RequestDispatcher rd = request.getRequestDispatcher("login.html");
            rd.include(request, response);
        }

        out.close();
    }
}