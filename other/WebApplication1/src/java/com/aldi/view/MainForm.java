package com.aldi.view;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author
 */
@WebServlet(name = "MainForm", urlPatterns = {"/MainForm"})
public class MainForm extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    public void tampilkan(String konten,HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession(true);
        String menu="<br><b>Master Data</b><br>"
                + "<a href=.>Customer</a><br>"
                + "<a href=.>Mobil</a><br><br>"
                + "<b>Transaksi</b><br>"
                + "<a href=.>Penyewaan</a><br>"
                + "<a href=.>Pengembalian</a><br><br>"
                + "<b>Laporan</b><br>"
                + "<a href=.>Penyewaan</a><br>"
                + "<a href=.>Pengembalian</a><br><br>"
                + "<a href=LoginController>Login</a><br><br>";

        String topMenu="<nav><ul>"
                + "<li><a href=.>Home</a></li>"
                + "<li><a href=#>Master Data</a>"
                + "<ul>"
                + "<li><a href=.>Customer</a></li>"
                + "<li><a href=.>Mobil</a></li>"
                + "</ul>"
                + "</li>"
                + "<li><a href=#>Transaksi</a>"
                + "<ul>"
                + "<li><a href=.>Penyewaan</a></li>"
                + "<li><a href=.>Pengembalian</a></li>"
                + "</ul>"
                + "</li>"
                + "<li><a href=#>Laporan</a>"
                + "<ul>"
                + "<li><a href=.>Penyewaan</a></li>"
                + "<li><a href=.>Pengembalian</a></li>"
                + "</ul>"
                + "</li>"
                + "<li><a href=LoginController>Login</a></li>"
                + "</ul>"
                + "</nav>";

        String userName="";
        if (!session.isNew()){
            try {
                userName = session.getAttribute("userName").toString();
            } catch (Exception ex){}

            if (!((userName == null) || userName.equals(""))){
                if (konten.equals("")){
                    konten = "<br><h1>Selamat Datang</h1><h2>Halo "+userName+"!</h2>";
                }

                try {
                    menu = session.getAttribute("menu").toString();
                } catch (Exception ex){}

                try {
                    topMenu = session.getAttribute("topMenu").toString();
                } catch (Exception ex){}
            }
        }
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<link href='style.css' rel='stylesheet' type='text/css' />");
            out.println("<title>Rent Car - Dede Aldian Firmansyah</title>"); 
            out.println("</head>");
            out.println("<body bgcolor=\"#808080\">");
            out.println("<center>");
            out.println("<table width=\"80%\" bgcolor=\"#eeeeee\"> ");
            out.println("<tr>");
            out.println("<td align=\"center\">");
            out.println("<img src=\"Tesla.png\" alt=\"Gambar\" width=\"100px\">");
            out.println("</td>");
            out.println("<td align=\"center\">");
            out.println("<br>");
            out.println("<h1 Style=\"margin-bottom:0px; margin-top:0px;\">");
            out.println("The Dede Aldian Firmansyah's Rent Cars");
            out.println("</h1>");
            out.println("<h4 Style=\"margin-bottom:0px; margin-top:0px;\">");
            out.println("Jl. Surya Kencana No. 1 Pamulang, Tangerang Selatan, Banten");
            out.println("</h4>");
            out.println("<br>");
            out.println("</td>");
            out.println("<td align=\"center\">");
            out.println("<img src=\"Tesla.png\" alt=\"Gambar\" width=\"100px\">");
            out.println("</td>");
            out.println("</tr>");
            out.println("<tr height=\"400\">");
            out.println("<td width=\"200\" align=\"center\" valign=\"top\" bgcolor=\"#eeffee\">");
            out.println("<div id='menu'>");
            out.println(menu);
            out.println("</div>");
            out.println("</td>");
            out.println("<td align=\"center\" valign=\"top\" bgcolor=\"#ffffff\" colspan=\"2\">");
            out.println(topMenu);
            out.println("<br>");
            out.println(konten);
            out.println("</td>");
            out.println("</tr>");
            out.println("<tr>");
            out.println("<td colspan=\"3\" align=\"center\" bgcolor=\"#eeeeff\">");
            out.println("<small>");
            out.println("Copyright &copy; 2025 Dede Aldian Firmansyah<br>");
            out.println("Jl. Surya Kencana No. 1 Pamulang, Tangerang Selatan, Banten<br>");
            out.println("</small>");
            out.println("</td>");
            out.println("</tr>");
            out.println("</table>");
            out.println("</center>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
