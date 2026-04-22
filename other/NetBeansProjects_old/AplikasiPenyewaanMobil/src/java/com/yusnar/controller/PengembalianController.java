/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.yusnar.controller;

import com.yusnar.model.Customer;
import com.yusnar.model.Mobil;
import com.yusnar.model.Sewa;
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
@WebServlet(name = "PengembalianController", urlPatterns = {"/PengembalianController"})
public class PengembalianController extends HttpServlet {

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
        String tlp = request.getParameter("tlp");
        String kodeMobil = request.getParameter("kodeMobil");
        String nama = request.getParameter("nama");
        String namaMobil = request.getParameter("namaMobil");
        String tglMulai = request.getParameter("tglMulai");
        String tglSelesai = request.getParameter("tglSelesai");
        String totalBiaya = request.getParameter("totalBiaya");
        String status = request.getParameter("status");
        String gambar = request.getParameter("gambar");
        String ulasan = request.getParameter("ulasan");
        String mulaiParameter = request.getParameter("mulai");
        String jumlahParameter = request.getParameter("jumlah");  
        String sewaDipilih = request.getParameter("sewaDipilih");
        
        if (tombol == null) tombol="";
        if (tlp == null) tlp="";
        if (nama == null) nama="";
        if (kodeMobil==null) kodeMobil="";
        if (namaMobil==null) namaMobil="";
        if (tglMulai==null) tglMulai="";
        if (tglSelesai==null) tglSelesai="";
        if (totalBiaya==null) totalBiaya="";
        if (status==null) status="";
        if (gambar==null) gambar="";
        if (ulasan==null) ulasan="";
        if (sewaDipilih == null) sewaDipilih="";
        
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
                if (!tlp.equals("")&&!kodeMobil.equals("")&&!gambar.equals("")&&!ulasan.equals("")){
                    sewa.setStatus("Return");
                    sewa.setTlp(tlp);
                    sewa.setKodeMobil(kodeMobil);
                    sewa.setGambar(gambar);
                    sewa.setUlasan(ulasan);
                    if (sewa.perbaruiStatus()&&sewa.bacaSewa(tlp, kodeMobil)){
                        tlp ="";
                        kodeMobil="";
                        nama = "";
                        namaMobil="";
                        tglMulai="";
                        tglSelesai="";
                        totalBiaya="";
                        status="";
                        ulasan="";
                        keterangan = "Sudah disimpan, Return dengan Total Biaya "+Integer.toString(sewa.getTotalBiaya())+" telah terkonfirmasi";
                    } else {
                        keterangan = sewa.getPesan();
                    }
                } else {
                    keterangan = "Tlp, Kode Mobil, Gambar, dan Ulasan  tidak boleh kosong";
                }
            }else if (tombol.equals("Cari")){
                if (!tlp.equals("")&&!kodeMobil.equals("")){
                    if (sewa.bacaSewaRent(tlp,kodeMobil)&&customer.baca(tlp)&&mobil.baca(kodeMobil)){
                        if (sewa.getTlp()==null||customer.getNama()==null||mobil.getNamaMobil()==null){
                            tlp = "";
                            kodeMobil="";
                            nama = "";
                            namaMobil="";
                            tglMulai="";
                            tglSelesai="";
                            totalBiaya="";
                            status="";
                            ulasan="";
                            keterangan = "Penyewaan tidak ditemukan";
                        }else{
                            tlp = sewa.getTlp();
                            kodeMobil=sewa.getKodeMobil();
                            nama = customer.getNama();
                            namaMobil=mobil.getNamaMobil();
                            tglMulai=sewa.getTglMulai();
                            tglSelesai=sewa.getTglSelesai();
                            totalBiaya=Integer.toString(sewa.getTotalBiaya());
                            status=sewa.getStatus();
                            gambar=sewa.getGambar();
                            if (sewa.getUlasan()==null){
                                ulasan="";
                            }else{
                                ulasan=sewa.getUlasan();
                            }
                            keterangan = "<br>";
                        }
                    } else {
                        tlp = "";
                        kodeMobil="";
                        nama = "";
                        namaMobil="";
                        tglMulai="";
                        tglSelesai="";
                        totalBiaya="";
                        status="";
                        ulasan="";
                        keterangan = "Penyewaan tidak ditemukan";
                    }
                } else {
                    keterangan = "Tlp dan Kode Mobil harus diisi";
                }
            } else if (tombol.equals("Pilih")){
                String[] resultArray = sewaDipilih.split("/");
                String tlpDipilih = resultArray[0];
                String kodeMobilDipilih = resultArray[1];
                if (!tlpDipilih.equals("")&&!kodeMobilDipilih.equals("")){
                    if (sewa.bacaSewaRent(tlpDipilih, kodeMobilDipilih)&&customer.baca(tlpDipilih)&&mobil.baca(kodeMobilDipilih)){
                        if (sewa.getTlp()==null||customer.getNama()==null||mobil.getNamaMobil()==null){
                            tlp = "";
                            kodeMobil="";
                            nama = "";
                            namaMobil="";
                            tglMulai="";
                            tglSelesai="";
                            totalBiaya="";
                            status="";
                            ulasan="";
                            keterangan = "Penyewaan tidak ditemukan";
                        }else{
                            tlp = sewa.getTlp();
                            kodeMobil=sewa.getKodeMobil();
                            nama = customer.getNama();
                            namaMobil=mobil.getNamaMobil();
                            tglMulai=sewa.getTglMulai();
                            tglSelesai=sewa.getTglSelesai();
                            totalBiaya=Integer.toString(sewa.getTotalBiaya());
                            status=sewa.getStatus();
                            gambar=sewa.getGambar();
                            if (sewa.getUlasan()==null){
                                ulasan="";
                            }else{
                                ulasan=sewa.getUlasan();
                            }
                            keterangan = "<br>";
                        }
                    } else {
                        keterangan = "Penyewaan tidak ditemukan";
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
                
                Object[][] listSewa = null;
                if (sewa.bacaDataRent(mulai,jumlah)){
                    listSewa = sewa.getList();
                } else {
                    keterangan = sewa.getPesan();
                }
                
                if (listSewa != null){
                    for (int i=0; i<listSewa.length; i++){
                        kontenLihat += "<tr>";
                        kontenLihat += "<td>";
                        kontenLihat += "<input type='radio' name='sewaDipilih' value='"+listSewa[i][0].toString()+"/"+listSewa[i][1].toString()+"'>";
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";                    
                        kontenLihat += listSewa[i][0].toString(); 
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";
                        kontenLihat += listSewa[i][1].toString(); 
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";
                        kontenLihat += listSewa[i][2].toString(); 
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";
                        kontenLihat += listSewa[i][3].toString(); 
                        kontenLihat += "</td>";
                        kontenLihat += "<td>";
                        kontenLihat += listSewa[i][4].toString(); 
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
            
            String konten = "<h2>Input Data Pengembalian Sewa Mobil</h2>"
                    + "<form action='PengembalianController' method='post'>"
                    + "<table>"
                    + "<tr>"
                    + "<td align='right'>Telepon</td>"
                    + "<td align='left'><input type='text' value='"+tlp+"' name='tlp' maxlength='15' size='15'><input type='submit' name='tombol' value='Cari'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Kode Mobil</td>"
                    + "<td align='left'><input type='text' value='"+kodeMobil+"' name='kodeMobil' maxlength='15' size='15'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Nama Customer</td>"
                    + "<td align='left'><input type='text' readonly value='"+nama+"' name='nama' maxlength='30' size='30'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Nama Mobil</td>"
                    + "<td align='left'><input type='text' readonly value='"+namaMobil+"' name='namaMobil' maxlength='30' size='30'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Tanggal Mulai</td>"
                    + "<td align='left'><input type='text' readonly value='"+tglMulai+"' name='tglMulai' maxlength='10' size='10'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Tanggal Selesai</td>"
                    + "<td align='left'><input type='text' readonly value='"+tglSelesai+"' name='tglSelesai' maxlength='10' size='10'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Total Biaya Sewa</td>"
                    + "<td align='left'>Rp.&nbsp;<input type='text' readonly value='"+totalBiaya+"' name='totalBiaya' maxlength='15' size='15'></td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td align='right'>Status Sewa</td>"
                    + "<td align='left'><input type='text' readonly value='"+status+"' name='status' maxlength='10' size='10'></td>"
                    + "</tr>"
                    + "<tr>" 
                    + "<td align='right'>Upload Bukti Pembayaran</td>"
                    + "<td align='left'><input type='file' id='gambar' name='gambar'></td>"
                    + "</tr>" 
                    + "<tr>"
                    + "<td align='right'>Ulasan</td>"
                    + "<td align='left'><input type='text' value='"+ulasan+"' name='ulasan' maxlength='50' size='50'></td>"
                    + "</tr>"
                    + "<tr>" 
                    + "<td colspan='2' align='center'><b>"+keterangan.replaceAll("\n", "<br>").replaceAll(";", ",")+"</b></td>" 
                    + "</tr>" 
                    + "<tr>" 
                    + "<td colspan='2' align='center'>" 
                    + "<table>" 
                    + "<tr>" 
                    + "<td align='center'><input type='submit' name='tombol' value='Simpan' style='width: 100px'></td>"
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
