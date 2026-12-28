package kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/login")
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String user=request.getParameter("user");
		String password=request.getParameter("password");
		out.println("<html><body>");
		if(user.equals("admin")&&password.equals("1234")) {
			out.println("<h2>login sucessful!</h2>");
			out.println("<h3>welcome :"+user+" </h3>");
		}
			else {
				out.println("<h3>invalid details</h3>");
			}
		out.println("</body></html>");
	}

}
