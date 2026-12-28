package kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class BillServlet
 */
@WebServlet("/BillServlet")
public class BillServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession(false);
		if(session==null) {
			response.sendRedirect("Setag.html");
			return;
			
		}
		int total=(Integer)session.getAttribute("total");
		int count=(Integer)session.getAttribute("count");
		out.println("<h2>Final Bill</h2>");
		out.println("Total Books."+count+"<br>");
		out.println("Total Amount: Rs."+total);
		session.invalidate();
	}



}
