/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.aldi.controller;

import com.aldi.model.Customer;
import com.aldi.model.Mobil;
import com.aldi.model.Sewa;
import com.aldi.view.MainForm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author
 */
@WebServlet(name = "PenyewaanController", urlPatterns = {"/PenyewaanController"})
public class PenyewaanController extends HttpServlet {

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
        Mobil mobil = new Mobil();
        Sewa sewa = new Sewa();
        String userName = "";
        
        String tombol = request.getParameter("tombol");
        String tombolCustomer = request.getParameter("tombolCustomer");
        String tlp = request.getParameter("tlp");
        String namaCustomer = request.getParameter("namaCustomer");
        String jk = request.getParameter("jk");
        String kota = request.getParameter("kota");
        String mulaiParameter = request.getParameter("mulai");
        String jumlahParameter = request.getParameter("jumlah");       
        String tlpDipilih = request.getParameter("tlpDipilih");
        String tombolMobil = request.getParameter("tombolMobil");
        String kodeMobil = request.getParameter("kodeMobil");
        String namaMobil = request.getParameter("namaMobil");
        String tipeMobil = request.getParameter("tipeMobil");
        String hargaSewa = request.getParameter("hargaSewa");
        String kodeMobilDipilih = request.getParameter("kodeMobilDipilih");
        String tglMulai = request.getParameter("tglMulai");
        String tglSelesai = request.getParameter("tglSelesai");
        
        if (tombol == null) tombol="";
        if (tombolCustomer == null) tombolCustomer="";
        if (tlp == null) tlp="";
        if (namaCustomer == null) namaCustomer="";
        if (jk == null) jk="";
        if (kota == null) kota="";
        if (tlpDipilih == null) tlpDipilih="";
        if (tombolMobil==null) tombolMobil="";
        if (kodeMobil==null) kodeMobil="";
        if (namaMobil==null) namaMobil="";
        if (tipeMobil==null) tipeMobil="";
        if (hargaSewa==null) hargaSewa="";
        if (kodeMobilDipilih==null) kodeMobilDipilih="";
        if (tglMulai==null) tglMulai="";
        if (tglSelesai==null) tglSelesai="";
        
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
            if (tombolCustomer.equals("Cari")){
                if (!tlp.equals("")){
                    if (customer.baca(tlp) && customer.getTlp() != null){
                        tlp = customer.getTlp();
                        namaCustomer = customer.getNama();
                        jk = customer.getJk();
                        kota = customer.getKota();
                        keterangan = "<br>";
                    } else {
                        tlp = "";
                        namaCustomer = "";
                        jk = "";
                        kota = "";
                        keterangan = "Customer dengan Telepon "+tlp+" tidak ada";
                    }
                } else {
                    keterangan = "Tlp harus diisi";
                }
            } else if (tombolCustomer.equals("Pilih")){
                if (!tlpDipilih.equals("")){
                    if (customer.baca(tlpDipilih) && customer.getTlp() != null){
                        tlp = customer.getTlp();
                        namaCustomer = customer.getNama();
                        jk = customer.getJk();
                        kota = customer.getKota();
                        keterangan = "<br>";
                    } else {
                        tlp = "";
                        namaCustomer = "";
                        jk = "";
                        kota = "";
                        keterangan = "Customer dengan Telepon "+tlp+" tidak ada";
                    }
                } else {
                    keterangan="Tidak ada yang dipilih";
                }
            }
            
            String kontenLihat = "";
            if (tombolCustomer.equals("Lihat") || tombolCustomer.equals("Sebelumnya") || tombolCustomer.equals("Berikutnya") || tombolCustomer.equals("Tampilkan")){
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
                kontenLihat += "<td align='center'><input type='submit' name='tombolCustomer' value='Sebelumnya' style='width: 100px'></td>";
                kontenLihat += "<td align='center'><input type='submit' name='tombolCustomer' value='Pilih' style='width: 60px'></td>";                 
                kontenLihat += "<td align='center'><input type='submit' name='tombolCustomer' value='Berikutnya' style='width: 100px'></td>";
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
                kontenLihat += "<td align='center'><input type='submit' name='tombolCustomer' value='Tampilkan' style='width: 90px'></td>";
                kontenLihat += "</tr>";
                kontenLihat += "</table>";
                kontenLihat += "</td>";
                kontenLihat += "</tr>";
            }
            
            if (tombolMobil.equals("Cari")){   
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
            } else if (tombolMobil.equals("Pilih")){   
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
            
            if (tombolMobil.equals("Lihat") || tombolMobil.equals("Sebelumnya") || tombolMobil.equals("Berikutnya") || tombolMobil.equals("Tampilkan")){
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
                kontenLihat += "<td align='center'><input type='submit' name='tombolMobil' value='Sebelumnya' style='width: 100px'></td>";
                kontenLihat += "<td align='center'><input type='submit' name='tombolMobil' value='Pilih' style='width: 60px'></td>";
                kontenLihat += "<td align='center'><input type='submit' name='tombolMobil' value='Berikutnya' style='width: 100px'></td>";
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
                kontenLihat += "<td align='center'><input type='submit' name='tombolMobil' value='Tampilkan' style='width: 90px'></td>";
                kontenLihat += "</tr>";
                kontenLihat += "</table>";
                kontenLihat += "</td>";
                kontenLihat += "</tr>";
            }
            
            if (!tombol.equals("")){
                if (tombol.equals("Simpan")){
                    if (!tlp.equals("") && !kodeMobil.equals("")){
                        sewa.setTlp(tlp);
                        sewa.setKodeMobil(kodeMobil);
                        sewa.setTglMulai(tglMulai);
                        sewa.setTglSelesai(tglSelesai);
                        sewa.setStatus("Rent");
                        int totalBiaya = 0;
                        try{
                            int harga = Integer.parseInt(hargaSewa);
                            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date dateMulai = dateFormat.parse(tglMulai);
                            Date dateSelesai = dateFormat.parse(tglSelesai);
                            long totalHari = TimeUnit.DAYS.convert(dateSelesai.getTime()-dateMulai.getTime(), TimeUnit.MILLISECONDS);
                            totalBiaya=harga*Math.abs((int)totalHari);
                            sewa.setTotalBiaya(harga*Math.abs((int)totalHari));
                        }catch(ParseException e){
                            System.out.print("Error parse date"+e);
                        }
                        if (sewa.simpan()){
                            tlp = "";
                            namaCustomer = "";
                            jk = "";
                            kota = "";
                            kodeMobil="";
                            namaMobil="";
                            tipeMobil="";
                            hargaSewa="";
                            tglMulai="";
                            tglSelesai="";
                            keterangan="Sudah disimpan, Rent dengan Total Biaya "+Integer.toString(totalBiaya);
                        } else {
                            keterangan="Gagal menyimpan:\n"+sewa.getPesan();
                        }
                    } else {
                        keterangan="Tlp dan kode mobil tidak boleh kosong";
                    }
                } else if (tombol.equals("Hapus")){
                    if (!tlp.equals("") && !kodeMobil.equals("")){
                        if (sewa.hapus(tlp, kodeMobil)){
                            tlp = "";
                            namaCustomer = "";
                            jk = "";
                            kota = "";
                            kodeMobil="";
                            namaMobil="";
                            tipeMobil="";
                            hargaSewa="";
                            tglMulai="";
                            tglSelesai="";
                            keterangan="Sudah dihapus";
                        } else {
                            keterangan="Gagal menghapus:\n"+sewa.getPesan();
                        }
                    } else {
                        keterangan="Tlp dan kode mobil tidak boleh kosong";
                    }
                }
            }
            
            String konten = "<h2>Input Data Penyewaan Mobil</h2>"
                    + "<form action='PenyewaanController' method='post'>"
                    + "<table>"
                    + "<tr>"
                    + "<td align='right'>Telepon</td>"
                    + "<td align='left'><input type='text' value='"+tlp+"' name='tlp' maxlength='15' style='width: 120px'>"
                    + "<input type='submit' name='tombolCustomer' value='Cari'><input type='submit' name='tombolCustomer' value='Lihat'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Nama</td>"
                    + "<td align='left'><input type='text' readonly value='"+namaCustomer+"' name='namaCustomer' style='width: 220px'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Jenis Kelamin</td>"
                    + "<td align='left'><input type='text' readonly value='"+jk+"' name='jk' style='width: 20px'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Alamat</td>"
                    + "<td align='left'><input type='text' readonly value='"+kota+"' name='kota' style='width: 220px'></td>"
                    + "</tr>";
            
                    if (!tombolCustomer.equals("")) {
                        if (!keterangan.equals("<br>")){
                            konten += "<tr>"
                                    + "<td colspan='2'><b>"+keterangan.replaceAll("\n", "<br>").replaceAll(";", ",")+"</b></td>"
                                    + "</tr>";
                        }
                        konten += kontenLihat;
                    }
            
            konten += "<tr>"
                    + "<td align='right'>Kode Mobil</td>"
                    + "<td align='left'><input type='text' value='"+kodeMobil+"' name='kodeMobil' maxlength='15' style='width: 120px'>"
                    + "<input type='submit' name='tombolMobil' value='Cari'><input type='submit' name='tombolMobil' value='Lihat'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Nama Mobil</td>"
                    + "<td align='left'><input type='text' readonly value='"+namaMobil+"' name='namaMobil' style='width: 220px'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Tipe Mobil</td>"
                    + "<td align='left'><input type='text' readonly value='"+tipeMobil+"' name='tipeMobil' style='width: 220px'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Harga Sewa</td>"
                    + "<td align='left'>Rp.&nbsp;<input type='text' readonly value='"+hargaSewa+"' name='hargaSewa' style='width: 150px'></td>"
                    + "</tr>";
            
                    if (!tombolMobil.equals("")) {
                        if (!keterangan.equals("<br>")){
                            konten += "<tr>"
                                    + "<td colspan='2'><b>"+keterangan.replaceAll("\n", "<br>").replaceAll(";", ",")+"</b></td>"
                                    + "</tr>";
                        }
                        konten += kontenLihat;
                    }
            
            konten += "<tr>"
                    + "<td align='right'>Tanggal Mulai</td>"
                    + "<td align='left'><input type='date' value='"+tglMulai+"' name='tglMulai'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Tanggal Selesai</td>"
                    + "<td align='left'><input type='date' value='"+tglSelesai+"' name='tglSelesai'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td colspan='2' align='center'>"
                    + "<table>"
                    + "<tr>"
                    + "<td align='center'><input type='submit' name='tombol' value='Simpan' style='width: 100px'></td>"
                    + "<td align='center'><input type='submit' name='tombol' value='Hapus' style='width: 100px'></td>"
                    + "</tr>"
                    + "</table>"
                    + "</td>"
                    + "</tr>";
            
                    if (!tombol.equals("") && !keterangan.equals("<br>")) {
                        konten += "<tr>"
                                + "<td colspan='2' align='center'><b>"+keterangan.replaceAll("\n", "<br>").replaceAll(";", ",")+"</b></td>"
                                + "</tr>";
                    }
            
            konten += "</table>"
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
