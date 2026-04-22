<%-- 
    Document   : validasi
    Created on : Oct 31, 2023, 10:42:08 PM
    Author     : yusna
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            String userId = request.getParameter("userId");
            String password = request.getParameter("password");
            Cookie cookie;
            if ((userId!=null)&&(userId.equalsIgnoreCase("YusnarSetiyadi_211011402186"))&&(password!=null)&&(password.equalsIgnoreCase("inipasswordnya"))){
                java.text.SimpleDateFormat waktu = new java.text.SimpleDateFormat("dd-MM-yyyy");
                java.util.Date waktuLogin = new java.util.Date();
                session.setAttribute("userLogin",userId);
                session.setMaxInactiveInterval(20);
                cookie=new Cookie("userPassword",password);
                cookie.setMaxAge(120);
                response.addCookie(cookie);
            }else{
                cookie=new Cookie("keterangan","Gagal-Login");
                cookie.setMaxAge(15);
                response.addCookie(cookie);
            }
            response.sendRedirect("index.jsp");
        %>
    </body>
</html>
