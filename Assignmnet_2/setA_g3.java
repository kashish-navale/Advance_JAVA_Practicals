package kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/PurchaseServlet")
public class PurchaseServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession(false);
		if(session==null) {
			response.sendRedirect("Setag.html");
			return;
			
		}
		String b[]=request.getParameterValues("book");
		int total=(Integer)session.getAttribute("total");
		int count=(Integer)session.getAttribute("count");
		int pagetotal=0;
		if(b!=null)
		{
			for(String book:b) {
				if(book.equals("Java")){
				pagetotal+=300;
				}
				else
					if(book.equals("Python")){
						pagetotal+=400;
				}
					else
						if(book.equals("C")){
							pagetotal+=500;
					}
				
				count++;
				
			}
			
		}
		total=total+pagetotal;
		
		session.setAttribute("total",total);
		session.setAttribute("count",count);
		
		out.println("<h2>Purchase Details</h2>");
		out.println("Page total:Rs."+pagetotal+"<br>");
		out.println("Total Books."+count+"<br>");
		out.println("<a href='BookServlet'>Buy More</a><br>");
		out.println("<a href='BillServlet'>Generate Bill</a>");
		
		
	}

}
