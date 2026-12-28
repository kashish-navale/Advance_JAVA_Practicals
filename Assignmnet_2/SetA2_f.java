
package kashish_servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/AdditionServlet")

public class AdditionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int n1 = Integer.parseInt(request.getParameter("num1"));

        int n2 = Integer.parseInt(request.getParameter("num2"));

        int sum = n1 + n2;

        out.println("<html><body>");

        out.println("<h2>Addition Result</h2>");

        out.println("First Number: " + n1 + "<br>");

        out.println("Second Number: " + n2 + "<br>");

        out.println("<h3>Sum = " + sum + "</h3>");

        out.println("</body></html>");
    }
}
