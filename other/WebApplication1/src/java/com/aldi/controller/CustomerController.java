/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.aldi.controller;

import com.aldi.model.Customer;
import com.aldi.model.Enkripsi;
import com.aldi.view.MainForm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 *
 * @author
 */
@WebServlet(name = "CustomerController", urlPatterns = {"/CustomerController"})
public class CustomerController extends HttpServlet {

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
        Customer customer = new Customer();
        Enkripsi enkripsi = new Enkripsi();
        String userName = "";
        
        String tombol = request.getParameter("tombol");
        String tlp = request.getParameter("tlp");
        String nama = request.getParameter("nama");
        String jk = request.getParameter("jk");
        String kota = request.getParameter("kota");
        String password = request.getParameter("password");
        String mulaiParameter = request.getParameter("mulai");
        String jumlahParameter = request.getParameter("jumlah");       
        String tlpDipilih = request.getParameter("tlpDipilih");
        
        if (tombol == null) tombol="";
        if (tlp == null) tlp="";
        if (nama == null) nama="";
        if (jk == null) jk="L";
        if (kota == null) kota="";
        if (password == null) password="";
        if (tlpDipilih == null) tlpDipilih="";
        
        int mulai = 0, jumlah = 10;
                
        try{
            mulai = Integer.parseInt(mulaiParameter);
        } catch (NumberFormatException ex){}
        
        try{
            jumlah = Integer.parseInt(jumlahParameter);
        } catch (NumberFormatException ex){}
        
        String keterangan="<br>";
        
        try {
            userName = session.getAttribute("userName").toString();
        } catch (Exception ex){}
        
        if (!((userName == null) || userName.equals(""))){
            
            if (tombol.equals("Simpan")){
                if (!tlp.equals("")){
                    customer.setTlp(tlp);
                    customer.setNama(nama);
                    customer.setJk(jk);
                    customer.setKota(kota);
                    String passwordEcrypted = "";
                    try {
                        passwordEcrypted = enkripsi.hashMD5(password);
                    } catch (Exception ex){}
                    customer.setPassword(passwordEcrypted);
                    
                    if (customer.simpan()){
                        tlp = "";
                        nama = "";
                        jk = "L";
                        kota = "";
                        password = "";
                        keterangan = "Sudah tersimpan";
                    } else {
                        keterangan = customer.getPesan();
                    }
                } else {
                    keterangan = "Tlp tidak boleh kosong";
                }
            } else if(tombol.equals("Perbarui")){
                if (!tlp.equals("")){
                    customer.setTlp(tlp);
                    customer.setNama(nama);
                    customer.setJk(jk);
                    customer.setKota(kota);
                    String passwordEcrypted = "";
                    try {
                        passwordEcrypted = enkripsi.hashMD5(password);
                    } catch (Exception ex){}
                    customer.setPassword(passwordEcrypted);
                    
                    if (customer.perbarui(customer.getTlp())){
                        tlp = "";
                        nama = "";
                        jk = "L";
                        kota = "";
                        password = "";
                        keterangan = "Sudah diperbarui";
                    } else {
                        keterangan = customer.getPesan();
                    }
                } else {
                    keterangan = "Tlp tidak boleh kosong";
                }
            }else if (tombol.equals("Hapus")){
                if (!tlp.equals("")){
                    if (customer.hapus(tlp)){
                        tlp = "";
                        nama = "";
                        jk = "L";
                        kota = "";
                        password = "";
                        keterangan = "Sudah dihapus";
                    } else {
                        keterangan = customer.getPesan();
                    }
                } else {
                    keterangan = "Tlp masih kosong";
                }
            } else if (tombol.equals("Cari")){
                if (!tlp.equals("")){
                    if (customer.baca(tlp) && customer.getTlp() != null){
                        tlp = customer.getTlp();
                        nama = customer.getNama();
                        jk = customer.getJk();
                        kota = customer.getKota();
                        password = customer.getPassword();
                        keterangan = "<br>";
                    } else {
                        tlp = "";
                        nama = "";
                        jk = "";
                        kota = "";
                        password = "";
                        keterangan = "Customer dengan Telepon "+tlp+" tidak ada";
                    }
                } else {
                    keterangan = "Tlp harus diisi";
                }
            } else if (tombol.equals("Pilih")){
                if (!tlpDipilih.equals("")){
                    if (customer.baca(tlpDipilih) && customer.getTlp() != null){
                        tlp = customer.getTlp();
                        nama = customer.getNama();
                        jk = customer.getJk();
                        kota = customer.getKota();
                        password = customer.getPassword();
                        keterangan = "<br>";
                    } else {
                        tlp = "";
                        nama = "";
                        jk = "";
                        kota = "";
                        password = "";
                        keterangan = "Customer dengan Telepon "+tlp+" tidak ada";
                    }
                } else {
                    keterangan="Tidak ada yang dipilih";
                }
            }
            
            String kontenLihat = "";
            if (tombol.equals("Lihat") || tombol.equals("Sebelumnya") || tombol.equals("Berikutnya") || tombol.equals("Tampilkan")){
                kontenLihat = "<tr>";
                kontenLihat += "<td colspan='2' align='center'>";
                kontenLihat += "<table>";
                
                if (tombol.equals("Sebelumnya")){
                    mulai -= jumlah;
                    if (mulai < 0 ) mulai=0;
                }
                
                if (tombol.equals("Berikutnya")){
                    mulai += jumlah;
                }
                
                Object[][] listCustomer = null;
                if (customer.bacaData(mulai,jumlah)){
                    listCustomer = customer.getList();
                } else {
                    keterangan = customer.getPesan();
                }
                
                if (listCustomer != null){
                    for (int i=0; i<listCustomer.length; i++){
                        kontenLihat += "<tr>";
                        kontenLihat += "<td>";
                        kontenLihat += "<input type='radio' name='tlpDipilih' value='"+listCustomer[i][0].toString()+"'>";
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";                    
                        kontenLihat += listCustomer[i][0].toString(); 
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";
                        kontenLihat += listCustomer[i][1].toString(); 
                        kontenLihat += "</td>";
                        kontenLihat += "</tr>";
                    }
                }
                
                kontenLihat += "</table>";
                kontenLihat += "</td>";
                kontenLihat += "</tr>";
                kontenLihat += "<tr>";
                kontenLihat += "<td colspan='2' align='center'>";  
                kontenLihat += "<table>";
                kontenLihat += "<tr>";
                kontenLihat += "<td align='center'><input type='submit' name='tombol' value='Sebelumnya' style='width: 100px'></td>";
                kontenLihat += "<td align='center'><input type='submit' name='tombol' value='Pilih' style='width: 60px'></td>";                 
                kontenLihat += "<td align='center'><input type='submit' name='tombol' value='Berikutnya' style='width: 100px'></td>";
                kontenLihat += "</tr>";
                kontenLihat += "<tr>";
                kontenLihat += "<td align='center'>Mulai <input type='text' name='mulai' value="+mulai+" style='width: 40px'></td>";
                kontenLihat += "<td>Jumlah";
                kontenLihat += "<select name='jumlah'>";
                for (int i=1; i<=10; i++) {
                    if (jumlah == (i*10)){
                        kontenLihat += "<option selected value="+i*10+">"+i*10+"</option>";
                    } else {
                        kontenLihat += "<option value="+i*10+">"+i*10+"</option>";
                    }
                }
                kontenLihat += "</select>";     
                kontenLihat += "</td>";
                kontenLihat += "<td align='center'><input type='submit' name='tombol' value='Tampilkan' style='width: 90px'></td>";
                kontenLihat += "</tr>";
                kontenLihat += "</table>";
                kontenLihat += "</td>";
                kontenLihat += "</tr>";
            }
            
            String konten = "<h2>Master Data Customer</h2>"
                    + "<form action='CustomerController' method='post'>"
                    + "<table>"
                    + "<tr>"
                    + "<td align='right'>Telepon</td>"
                    + "<td align='left'><input type='text' value='"+tlp+"' name='tlp' maxlength='15' size='15'><input type='submit' name='tombol' value='Cari'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Nama</td>"
                    + "<td align='left'><input type='text' value='"+nama+"' name='nama' maxlength='30' size='30'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Jenis Kelamin</td>"
                    + "<td align='left'>"
                    + "<select name='jk'>";
            
            int iJk = "L".equals(jk)?1:2;
            for (int i=1; i<=2; i++) {
                if (i==iJk){
                    String vJk = i==1?"L":"P";
                    konten += "<option selected value='"+vJk+"'>"+vJk+"</option>";
                } else {
                    String vJk = i==1?"L":"P";
                    konten += "<option value='"+vJk+"'>"+vJk+"</option>";
                }
            }
            
            konten += "</select>"
                    + "</td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Alamat</td>"
                    + "<td align='left'><input type='text' value='"+kota+"' name='kota' maxlength='30' size='30'></td>"
                    + "</tr>"
                    + "<tr>" 
                    + "<td align='right'>Password</td>" 
                    + "<td align='left'><input type='password' value='"+password+"' name='password' maxlength='30' size='30'></td>" 
                    + "</tr>"
                    + "<tr>" 
                    + "<td colspan='2' align='center'><b>"+keterangan.replaceAll("\n", "<br>").replaceAll(";", ",")+"</b></td>" 
                    + "</tr>" 
                    + "<tr>" 
                    + "<td colspan='2' align='center'>" 
                    + "<table>" 
                    + "<tr>" 
                    + "<td align='center'><input type='submit' name='tombol' value='Simpan' style='width: 100px'></td>"
                    + "<td align='center'><input type='submit' name='tombol' value='Perbarui' style='width: 100px'></td>"
                    + "<td align='center'><input type='submit' name='tombol' value='Hapus' style='width: 100px'></td>" 
                    + "<td align='center'><input type='submit' name='tombol' value='Lihat' style='width: 100px'></td>" 
                    + "</tr>" 
                    + "</table>" 
                    + "</td>" 
                    + "</tr>"
                    + kontenLihat
                    + "</table>" 
                    + "</form>";
            
            new MainForm().tampilkan(konten, request, response);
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
