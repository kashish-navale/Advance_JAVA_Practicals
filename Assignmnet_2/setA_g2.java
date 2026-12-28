package kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.*;

@WebServlet("/Setag")
public class Setag extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String user=request.getParameter("username");
		String pass=request.getParameter("password");
		if (user.equals("admin") && pass.equals("1234"))
		{
			HttpSession session=request.getSession();
			session.setAttribute("total", 0);
			session.setAttribute("count",0);
			response.sendRedirect("BookServlet");
		}
		else {
			out.println("Invalid Login!!");
		}
	}

}
