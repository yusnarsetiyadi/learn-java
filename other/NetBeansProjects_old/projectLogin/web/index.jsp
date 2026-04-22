<%-- 
    Document   : index
    Created on : Oct 31, 2023, 10:23:05 PM
    Author     : yusna
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Materi Session dan Cookies</title>
    </head>
    <body>
        <%
            Cookie[] cookies = request.getCookies();
            String userLogin = "";
            String userPassword = "";
            String waktuLogin = "";
            java.util.Date saatIni = new java.util.Date();
            java.text.SimpleDateFormat tanggal = new java.text.SimpleDateFormat("dd-MM-yyyy");
            java.text.SimpleDateFormat waktu = new java.text.SimpleDateFormat("HH:mm:ss");
            if (!session.isNew()){
                try{
                    userLogin = session.getAttribute("userLogin").toString();
                    userPassword = cookies[1].getValue();
                }catch(Exception ex){}
            }    
            if (!userLogin.equals("")){
        %>
        <div align="center">
            <h2>ANDA SUDAH LOGIN</h2>
            Berikut data login anda:<br>
            User ID: <%=userLogin %><br>
            Password: <%=userPassword %><br>
            Login pada waktu:<%=waktu.format(saatIni)%> tanggal:<%=tanggal.format(saatIni)%><br>
        </div>
        <% }else { %>
        <form action="validasi.jsp" method="post">
            <table align="center">
                <tr>
                    <th colspan="2" align="center"><h3>LOGIN</h3></th>
                </tr>
                <tr>
                    <td width="100px">User ID</td>
                    <td><input type="text" name="userId"></td>
                </tr>
                <tr>
                    <td width="100px">Password</td>
                    <td><input type="password" name="password"></td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <h3><input type="submit" value="Login"></h3>
                    </td>
                </tr>
            </table>
        </form>
        <%
            if (cookies.length==2){
        %>        
            <p align="center">User ID dan Password yang anda masukkan salah</p>
            <p align="center">Pesan error dari cookie: <%=cookies[1].getValue() %></p>
        <%    
            }
        %>
        <%}%>
    </body>
</html>
