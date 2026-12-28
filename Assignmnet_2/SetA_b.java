package kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/ServletInfo")
public class ServletInfo extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String ip=request.getRemoteAddr();
		String browser=request.getHeader("User");
		String server=request.getServletContext().getServerInfo();
        String os=System.getProperty("os_name");
        out.println("<html><body>");
        out.println("<h2> HTTP servlet Information </h2>");
        out.println("<p>Client IP Address:"+ip+"</p>");
        out.println("<p>browser type:"+browser+"</p>");
        out.println("<p>server:"+server+"</p>");
        out.println("<p>operating system:"+os+"</p>");
        out.println("</body></html>");

	}

}
