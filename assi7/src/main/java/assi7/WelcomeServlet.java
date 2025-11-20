package assi7;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();

        String username = (String) session.getAttribute("username");

        if (username == null) {
        	out.println("<!DOCTYPE html><html lang='en'><head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Welcome</title>");
            out.println("<script src='https://cdn.tailwindcss.com'></script>"); // Include CDN
            out.println("</head><body class='font-sans grid place-items-center min-h-screen bg-gray-100'>");
            
            out.println("<div class='bg-white p-8 rounded-lg shadow-lg text-center'>");
            out.println("<h2 class='text-3xl font-bold text-gray-800'>Login First!</h2>");
            out.println("<a href='login.html' class='mt-6 inline-block px-6 py-2 bg-blue-600 text-white font-semibold rounded-md hover:bg-blue-700 transition-colors'>Go to Login</a>");
            out.println("</div>");

            out.println("</body></html>");
        } else {
        	

            out.println("<!DOCTYPE html><html lang='en'><head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Welcome</title>");
            out.println("<script src='https://cdn.tailwindcss.com'></script>"); // Include CDN
            out.println("</head><body class='font-sans grid place-items-center min-h-screen bg-gray-100'>");
            
            out.println("<div class='bg-white p-8 rounded-lg shadow-lg text-center'>");
            out.println("<h2 class='text-3xl font-bold text-gray-800'>Welcome, " + username + "!</h2>");
            out.println("<p class='mt-4 text-gray-600'>You have successfully logged in.</p>");
            out.println("<br>");
            out.println("<a href='logout' class='mt-6 inline-block px-6 py-2 bg-red-600 text-white font-semibold rounded-md hover:bg-red-700 transition-colors'>Logout</a>");
            out.println("</div>");

            out.println("</body></html>");
        }

        out.close();
    }
}