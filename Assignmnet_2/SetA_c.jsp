<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.Date"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP object info</title>
</head>
<body>
<h3>current date and time</h3>
<%
out.println(new Date());
%>
<h3> to get Header information</h3>
<%
out.println("browser:"+request.getHeader("User"));
out.println("ip adress:"+request.getRemoteAddr());
%>
<h3>response to display message</h3>
<%
out.println("welcome to jsp page");
%>
<h3>current session</h3>
<%
out.println(session.getId());
%>
<h3>to add cookie</h3>
<%
Cookie c=new Cookie("username","kashish");
c.setMaxAge(60);
c.setPath(request.getContextPath().isEmpty()?"/":request.getContextPath());
response.addCookie(c);
out.println("cookie added sucessfully!");
%>
</body>
</html>
