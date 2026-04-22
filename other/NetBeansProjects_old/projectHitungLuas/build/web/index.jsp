<%-- 
    Document   : index
    Created on : Nov 1, 2023, 9:23:38 AM
    Author     : yusna
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Menghitung Luas Persegi Panjang</title>
    </head>
    <body>
        <h2 align="center">Menghitung Luas Persegi Panjang - Yusnar Setiyadi</h2>
        <hr color="red">
        <br>
        <form action="hitungLuasPersegiPanjang" method="post">
            <table>
                <tr>
                    <td width="100px"><font color="purple">Panjang</font></td>
                    <td><strong>:</strong><input type="text" name="panjang"></td>
                </tr>
                <tr>
                    <td width="100px"><font color="purple">Lebar</font></td>
                    <td><strong>:</strong><input type="text" name="lebar"></td>
                </tr>
            </table>
            <br>
            <input type="submit" value="Hitung">
            <br>
            <br>
            <table>
                <tr>
                    <td width="175px"><font color="purple">Panjang</font></td>
                    <td width="181px"><font color="purple">Lebar</font></td>
                    <td><font color="purple">Luas</font></td>
                </tr>
                <tr>
                    <td colspan="3"><hr width="400px" align="left" color="red" style="border-width: 2px;"></td>
                </tr>
                <tr>
                    <td width="175px"><font color="purple"></font></td>
                    <td width="181px"><font color="purple"></font></td>
                    <td><font color="purple">0</font></td>
                </tr>
            </table>
        </form>
    </body>
</html>
