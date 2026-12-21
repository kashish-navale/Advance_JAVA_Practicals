package Kashish_servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.*;
@WebServlet("/Greeting")
public class Greeting extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		Date d=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("HH");
		int  hour=Integer.parseInt(sdf.format(d));
		if(hour>= 5 && hour<12)
		{
		out.println("<h2>Good Morning</h2>");
	}else if(hour>=12 && hour<17)
	{
		out.println("<h2>Good Afternoon</h2>");
	}else if(hour>=17 && hour<21)
	{
		out.println("<h2>Good evening</h2>");
	}else
	{
		out.println("<h2>Good night</h2>");
	}
}
}
