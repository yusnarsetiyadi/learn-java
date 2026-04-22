/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package proses;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author yusna
 */
@WebServlet(name = "hitungLuasPersegiPanjang", urlPatterns = {"/hitungLuasPersegiPanjang"})
public class hitungLuasPersegiPanjang extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String Panjang = request.getParameter("panjang");
        String Lebar = request.getParameter("lebar");
        int p = Integer.parseInt(Panjang);
        int l = Integer.parseInt(Lebar);
        int total = p*l;
        
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet hitungLuasPersegiPanjang</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h2 align=\"center\">Menghitung Luas Persegi Panjang - Yusnar Setiyadi</h2>");
            out.println("<hr color=\"red\">");
            out.println("<br>");
            out.println("<form action=\"hitungLuasPersegiPanjang\" method=\"post\">");
            out.println("<table>");
            out.println("<tr>");
            out.println("<td width=\"100px\"><font color=\"purple\">Panjang</font></td>");
            out.println("<td><strong>:</strong><input type=\"text\" name=\"panjang\"></td>");
            out.println("</tr>");
            out.println("<tr>");
            out.println("<td width=\"100px\"><font color=\"purple\">Lebar</font></td>");
            out.println("<td><strong>:</strong><input type=\"text\" name=\"lebar\"></td>");
            out.println("</tr>");
            out.println("</table>");
            out.println("<br>");
            out.println("<input type=\"submit\" value=\"Hitung\">");
            out.println("<br>");
            out.println("<br>");
            out.println("<table>");
            out.println("<tr>");
            out.println("<td width=\"175px\"><font color=\"purple\">Panjang</font></td>");
            out.println("<td width=\"181px\"><font color=\"purple\">Lebar</font></td>");
            out.println("<td><font color=\"purple\">Luas</font></td>");
            out.println("</tr>");
            out.println("<tr>");
            out.println("<td colspan=\"3\"><hr width=\"400px\" align=\"left\" color=\"red\" style=\"border-width: 2px;\"></td>");
            out.println("</tr>");
            out.println("<tr>");
            out.println("<td width=\"175px\"><font color=\"purple\">"+p+"</font></td>");
            out.println("<td width=\"181px\"><font color=\"purple\">"+l+"</font></td>");
            out.println("<td><font color=\"purple\">"+total+"</font></td>");
            out.println("</tr>");
            out.println("</table>");
            out.println("</form>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
