package Kashish_servlet;

	import jakarta.servlet.ServletException;
	import jakarta.servlet.annotation.WebServlet;
	import jakarta.servlet.http.HttpServlet;
	import jakarta.servlet.http.HttpServletRequest;
	import jakarta.servlet.http.HttpServletResponse;
	import java.io.*;
import java.util.Date;
	@WebServlet("/CurrentDateAndTime")
	public class CurrentDateAndTime extends HttpServlet{
		private static final long serialVersionUID = 1L;
		protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			Date d=new Date();
			out.println("<h2>current date and time:</h2>"+d);
		}
	}


