package kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/Book")
public class Book extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String user=request.getParameter("user");
		String password=request.getParameter("password");
		String book=request.getParameter("book");
		int qty=Integer.parseInt(request.getParameter("qty"));
		double price=Double.parseDouble(request.getParameter("price"));
		HttpSession session=request.getSession();
		out.println("<html><body>");
		if(user.equals("admin")&&password.equals("1234")) {
			out.println("<h2>login sucessful!</h2>");
			out.println("<h3>welcome :"+user+" </h3>");
		}
		double total=qty*price;
		session.setAttribute("user", user);
		session.setAttribute("book", book);
		session.setAttribute("qty", qty);
		session.setAttribute("total", total);
		out.println("<h2>book purchase bill!</h2>");
		out.println("<p>Book Name:"+book+"</p>");
		out.println("<p>Book quantity:"+qty+"</p>");
		out.println("<p>Book price:"+price+"</p>");
		out.println("<p>Total:"+total+"</p>");
		out.println("</body></html>");
	}

}
