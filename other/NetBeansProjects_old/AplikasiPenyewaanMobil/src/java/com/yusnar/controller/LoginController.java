/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.yusnar.controller;

import com.yusnar.model.Customer;
import com.yusnar.model.Enkripsi;
import com.yusnar.view.MainForm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 *
 * @author yusna
 */
@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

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
        
        HttpSession session = request.getSession(true);
        String userName="";
        
        try {
            userName = session.getAttribute("userName").toString();
        } catch (Exception ex){}
        
        if (((userName == null) || userName.equals(""))){
            String userId = request.getParameter("userId");
            String password = request.getParameter("password");
            
            String konten = "<br><form action=LoginController method=post>" 
                    + "<table>"
                    + "<tr>"
                    + "<td>Phone</td><td><input type=text name=userId></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td>Password</td><td><input type=password name=password></td>"
                    + "</tr>"
                    + "</table>"
                    + "<br>"
                    + "<input type=submit value=Login>"
                    + "</form>";
            String pesan = "";
            
            if (userId == null){
            } else if (userId.equals("")){
                pesan = "<br><br><font style='color:red'>User ID harus diisi</font>";
            } else {
                Customer customer = new Customer();
                Enkripsi enkripsi = new Enkripsi();
                
                pesan = "<br><br><font style='color:red'>User ID atau password salah</font>";
              
                if (customer.baca(userId)){
                    String passwordEncrypted = "";
                    
                    try {
                        passwordEncrypted = enkripsi.hashMD5(password);
                    } catch (Exception ex){}
                    
                    if (passwordEncrypted.equals(customer.getPassword())){
                        pesan = "";
                        session.setAttribute("userName",customer.getNama().equals("")?"No Name":customer.getNama());
                        String menu="<br><b>Master Data</b><br>"
                                + "<a href=CustomerController>Customer</a><br>"
                                + "<a href=MobilController>Mobil</a><br><br>"
                                + "<b>Transaksi</b><br>"
                                + "<a href=PenyewaanController>Penyewaan</a><br>"
                                + "<a href=PengembalianController>Pengembalian</a><br><br>"
                                + "<b>Laporan</b><br>"
                                + "<a href=LaporanPenyewaanController>Penyewaan</a><br>"
                                + "<a href=LaporanPengembalianController>Pengembalian</a><br><br>"
                                + "<a href=LogoutController>Logout</a><br><br>";
                        session.setAttribute("menu", menu);
                        
                        String topMenu="<nav><ul>"
                                + "<li><a href=.>Home</a></li>"
                                + "<li><a href=#>Master Data</a>"
                                + "<ul>"
                                + "<li><a href=CustomerController>Customer</a></li>"
                                + "<li><a href=MobilController>Mobil</a></li>"
                                + "</ul>"
                                + "</li>"
                                + "<li><a href=#>Transaksi</a>"
                                + "<ul>"
                                + "<li><a href=PenyewaanController>Penyewaan</a></li>"
                                + "<li><a href=PengembalianController>Pengembalian</a></li>"
                                + "</ul>"
                                + "</li>"
                                + "<li><a href=#>Laporan</a>"
                                + "<ul>"
                                + "<li><a href=LaporanPenyewaanController>Penyewaan</a></li>"
                                + "<li><a href=LaporanPengembalianController>Pengembalian</a></li>"
                                + "</ul>"
                                + "</li>"
                                + "<li><a href=LogoutController>Logout</a></li>"
                                + "</ul>"
                                + "</nav>";
                        session.setAttribute("topMenu", topMenu);
                        
                        session.setMaxInactiveInterval(15*60); // 15 x 60 detik = 15 menit
                        konten = "";
                    }
                } else {
                    if (!customer.getPesan().substring(0, 3).equals("Tlp")){
                        pesan = "<br><br><font style='color:red'>"+customer.getPesan().replace("\n", "<br>")+"</font>";
                    }
                }
            }
            
            new MainForm().tampilkan(konten+pesan, request, response);
        } else {
            response.sendRedirect(".");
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
