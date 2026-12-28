package kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		if(session==null) {
			response.sendRedirect("Setag.html");
			return;
			
		}
		PrintWriter out=response.getWriter();
		out.println("<h2>Book Purchase</h2>");
		out.println("<form action='PurchaseServlet' method='post'>");
        out.println("<input type='checkbox' name='book' value='Python'>Python Rs.400<br>");
        out.println("<input type='checkbox' name='book' value='Java'>Java Rs.300<br>");
        out.println("<input type='checkbox' name='book' value='C'>C Rs.500<br>");
        out.println("<input type='submit' value='Purchase'>");
        out.println("</form>");
	}

	

}
