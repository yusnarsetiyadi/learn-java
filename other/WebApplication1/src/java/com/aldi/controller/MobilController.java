/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.aldi.controller;

import com.aldi.model.Mobil;
import com.aldi.view.MainForm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author
 */
@WebServlet(name = "MobilController", urlPatterns = {"/MobilController"})
public class MobilController extends HttpServlet {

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
        Mobil mobil = new Mobil();
        String userName = "";
        
        String tombol = request.getParameter("tombol");
        String kodeMobil = request.getParameter("kodeMobil");
        String namaMobil = request.getParameter("namaMobil");
        String tipeMobil = request.getParameter("tipeMobil");
        String hargaSewa = request.getParameter("hargaSewa");
        String mulaiParameter = request.getParameter("mulai");
        String jumlahParameter = request.getParameter("jumlah");       
        String kodeMobilDipilih = request.getParameter("kodeMobilDipilih");
        
        if (tombol==null) tombol="";
        if (kodeMobil==null) kodeMobil="";
        if (namaMobil==null) namaMobil="";
        if (tipeMobil==null) tipeMobil="";
        if (hargaSewa==null) hargaSewa="0";
        if (kodeMobilDipilih==null) kodeMobilDipilih="";
        
        int mulai=0, jumlah=10;
        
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
                if (!kodeMobil.equals("")){
                    mobil.setKodeMobil(kodeMobil);
                    mobil.setNamaMobil(namaMobil);
                    mobil.setTipeMobil(tipeMobil);
                    mobil.setHargaSewa(Integer.parseInt(hargaSewa));
                    
                    if (mobil.simpan()){
                        kodeMobil="";
                        namaMobil="";
                        tipeMobil="";
                        hargaSewa="0";
                        keterangan="Sudah tersimpan";              
                    } else {                        
                        keterangan="Gagal menyimpan:\n"+mobil.getPesan();                            
                    }
                } else {
                    keterangan="Gagal menyimpan, kode mobil tidak boleh kosong";
                }
            }else if(tombol.equals("Perbarui")){
                if (!kodeMobil.equals("")){
                    mobil.setKodeMobil(kodeMobil);
                    mobil.setNamaMobil(namaMobil);
                    mobil.setTipeMobil(tipeMobil);
                    mobil.setHargaSewa(Integer.parseInt(hargaSewa));
                    
                    if (mobil.perbarui(mobil.getKodeMobil())){
                        kodeMobil="";
                        namaMobil="";
                        tipeMobil="";
                        hargaSewa="0";
                        keterangan="Sudah diperbarui";              
                    } else {                        
                        keterangan="Gagal menyimpan:\n"+mobil.getPesan();                            
                    }
                } else {
                    keterangan="Gagal menyimpan, kode mobil tidak boleh kosong";
                }
            } else if (tombol.equals("Hapus")){
               if (!kodeMobil.equals("")){
                    if (mobil.hapus(kodeMobil)){  
                        kodeMobil="";
                        namaMobil="";
                        tipeMobil="";
                        hargaSewa="0";
                        keterangan="Data sudah dihapus";
                    } else {                        
                        keterangan="Kode mobil tersebut tidak ada, atau ada kesalahan:\n"+mobil.getPesan();                        
                    } 
                } else {
                    keterangan="Kode mobil masih kosong";
                }
            } else if (tombol.equals("Cari")){   
                if (!kodeMobil.equals("")){
                    if (mobil.baca(kodeMobil) && mobil.getKodeMobil() != null){
                        kodeMobil=mobil.getKodeMobil();
                        namaMobil=mobil.getNamaMobil(); 
                        tipeMobil=mobil.getTipeMobil(); 
                        hargaSewa=Integer.toString(mobil.getHargaSewa());
                        keterangan="<br>";
                    } else {       
                        kodeMobil="";
                        namaMobil=""; 
                        tipeMobil=""; 
                        hargaSewa=Integer.toString(0);
                        keterangan="Kode mobil tersebut tidak ada";                        
                    } 
                } else {
                    keterangan="Kode mobil masih kosong";
                }
            } else if (tombol.equals("Pilih")){   
                if (!kodeMobilDipilih.equals("")){
                    if (mobil.baca(kodeMobilDipilih) && mobil.getKodeMobil() != null){
                        kodeMobil=mobil.getKodeMobil();
                        namaMobil=mobil.getNamaMobil();
                        tipeMobil=mobil.getTipeMobil();
                        hargaSewa=Integer.toString(mobil.getHargaSewa());
                        keterangan="<br>";
                    } else {
                        kodeMobil="";
                        namaMobil=""; 
                        tipeMobil=""; 
                        hargaSewa=Integer.toString(0);
                        keterangan="Kode mobil tersebut tidak ada";                        
                    } 
                } else {
                    keterangan="Tidak ada yang dipilih";
                }
            }
            
            String kontenLihat = "";
            if (tombol.equals("Lihat") || tombol.equals("Sebelumnya") || tombol.equals("Berikutnya") || tombol.equals("Tampilkan")){
                kontenLihat += "<tr>";
                kontenLihat += "<td colspan='2' align='center'>";
                kontenLihat += "<table>";
                
                if (tombol.equals("Sebelumnya")){
                    mulai -= jumlah;
                    if (mulai < 0 ) mulai=0;
                }
                
                if (tombol.equals("Berikutnya")){
                    mulai += jumlah;
                }
                
                Object[][] listMobil = null;
                if (mobil.bacaData(mulai,jumlah)){
                    listMobil = mobil.getList();
                } else {
                    keterangan = mobil.getPesan();
                }
                
                if (listMobil != null){
                    for (int i=0; i<listMobil.length; i++){
                        kontenLihat += "<tr>";
                        kontenLihat += "<td>";
                        kontenLihat += "<input type='radio' name='kodeMobilDipilih' value='"+listMobil[i][0].toString()+"'>";
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";
                        kontenLihat += listMobil[i][0].toString();
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";
                        kontenLihat += listMobil[i][1].toString();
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
            
            String konten = "<h2>Master Data Mobil</h2>";
            konten += "<form action='MobilController' method='post'>";
            konten += "<table>";
            konten += "<tr>";
            konten += "<td align='right'>Kode Mobil</td>";
            konten += "<td align='left'><input type='text' value='"+kodeMobil+"' name='kodeMobil' maxlength='15' size='15'><input type='submit' name='tombol' value='Cari'></td>";
            konten += "</tr>";
            konten += "<tr>";
            konten += "<td align='right'>Nama Mobil</td>";
            konten += "<td align='left'><input type='text' value='"+namaMobil+"' name='namaMobil' maxlength='30' size='30'></td>";
            konten += "</tr>";
            konten += "<tr>";
            konten += "<td align='right'>Tipe Mobil</td>";
            konten += "<td align='left'>";
            konten += "<select name='tipeMobil'>";
            
            String[] tipe = {"Sedan","SUV","Hatchback","Kombi","Coupe","Convertible","MPV","Truk","Minivan","Crossover","Sportscar","Electric Vehicle","Hybrid","Luxury Car","Off-Road Vehicle"};
            for (int i=0; i<tipe.length; i++) {
                if (tipe[i] == null ? tipeMobil == null : tipe[i].equals(tipeMobil)){
                    konten += "<option selected value='"+tipe[i]+"'>"+tipe[i]+"</option>";
                }else{
                    konten += "<option value='"+tipe[i]+"'>"+tipe[i]+"</option>";
                }
            }
            
            konten += "</select>";
            konten += "</td>";
            konten += "</tr>";
            konten +=  "<tr>";
            konten += "<td align='right'>Harga Sewa</td>";
            konten += "<td align='left'>Rp.&nbsp;<input type='text' value="+hargaSewa+" name='hargaSewa' maxlength='15' size='15'></td>";
            konten += "</tr>";
            konten += "<tr>";
            konten += "<td colspan='2' align='center'><b>"+keterangan.replaceAll("\n", "<br>").replaceAll(";", ",")+"</b></td>";
            konten += "</tr>";
            konten += "<tr>";
            konten += "<td colspan='2' align='center'>";
            konten += "<table>";
            konten += "<tr>";
            konten += "<td align='center'><input type='submit' name='tombol' value='Simpan' style='width: 100px'></td>";
            konten += "<td align='center'><input type='submit' name='tombol' value='Perbarui' style='width: 100px'></td>";
            konten += "<td align='center'><input type='submit' name='tombol' value='Hapus' style='width: 100px'></td>";
            konten += "<td align='center'><input type='submit' name='tombol' value='Lihat' style='width: 100px'></td>";
            konten += "</tr>";
            konten += "</table>";
            konten += "</td>";
            konten += "</tr>";
            konten += kontenLihat;
            konten += "</table>";
            konten += "</form>";
            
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
