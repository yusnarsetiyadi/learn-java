/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aldi.model;

import java.io.ByteArrayOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRResultSetDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRRtfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.oasis.JROdtExporter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.engine.xml.JRXmlLoader;

/**
 *
 * @author
 */
public class Sewa {
    private String tlp,kodeMobil,tglMulai,tglSelesai,status,gambar,ulasan;
    int totalBiaya;
    private Object[][] list;
    private String pesan;
    private byte[] pdfasbytes;
    private final Koneksi koneksi = new Koneksi();

    public String getTlp() {
        return tlp;
    }

    public void setTlp(String tlp) {
        this.tlp = tlp;
    }

    public String getKodeMobil() {
        return kodeMobil;
    }

    public void setKodeMobil(String kodeMobil) {
        this.kodeMobil = kodeMobil;
    }

    public String getTglMulai() {
        return tglMulai;
    }

    public void setTglMulai(String tglMulai) {
        this.tglMulai = tglMulai;
    }

    public String getTglSelesai() {
        return tglSelesai;
    }

    public void setTglSelesai(String tglSelesai) {
        this.tglSelesai = tglSelesai;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = pesan;
    }

    public int getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(int totalBiaya) {
        this.totalBiaya = totalBiaya;
    }

    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }

    public Object[][] getList() {
        return list;
    }

    public void setList(Object[][] list) {
        this.list = list;
    }

    public String getUlasan() {
        return ulasan;
    }

    public void setUlasan(String ulasan) {
        this.ulasan = ulasan;
    }

    public byte[] getPdfasbytes() {
        return pdfasbytes;
    }

    public void setPdfasbytes(byte[] pdfasbytes) {
        this.pdfasbytes = pdfasbytes;
    }

    public boolean simpan(){
        boolean adaKesalahan = false;
        Connection connection; 
 
        if ((connection = koneksi.getConnection()) != null){
            int jumlahSimpan=0;
            boolean simpan = false; 
            String SQLStatement="";
            PreparedStatement preparedStatement;
 
            try {  
                simpan = true;
                SQLStatement = "insert into tbsewa(tlp, kodemobil, tglmulai, tglselesai, totalbiaya, status) values (?,?,?,?,?,?)"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, tlp);
                    preparedStatement.setString(2, kodeMobil);
                    preparedStatement.setString(3, tglMulai);
                    preparedStatement.setString(4, tglSelesai);
                    preparedStatement.setInt(5, totalBiaya);
                    preparedStatement.setString(6, status);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal menyimpan data penyewaan";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbsewa\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean hapus(String Tlp, String KodeMobil){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            int jumlahHapus;
            Statement sta;
            
            try { 
                String SQLStatemen = "delete from tbsewa where tlp='"+Tlp+"' and kodemobil='"+KodeMobil+"'"; 
                sta = connection.createStatement(); 
                jumlahHapus = sta.executeUpdate(SQLStatemen);                    
                
                if (jumlahHapus < 1){
                    pesan = "Data nilai untuk Tlp " + Tlp + " dan kode mobil  " + KodeMobil + " tidak ditemukan";
                    adaKesalahan = true;
                }
                
                sta.close();
                connection.close();
            } catch (SQLException ex){
                adaKesalahan = true; 
                pesan = "Tidak dapat membuka tabel tbsewa\n"+ex;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
        
        return !adaKesalahan;
    }
    
    public boolean bacaSewa(String Tlp, String KodeMobil){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "select * from tbsewa where tlp like '%"+Tlp+"%' and kodemobil like '%"+KodeMobil+"%'";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                while(resultSet.next()){
                    setTlp(resultSet.getString("tlp"));
                    setKodeMobil(resultSet.getString("kodemobil"));
                    setTglMulai(resultSet.getString("tglmulai"));
                    setTglSelesai(resultSet.getString("tglselesai"));
                    setTotalBiaya(resultSet.getInt("totalbiaya"));
                    setStatus(resultSet.getString("status"));
                    setGambar(resultSet.getString("gambar"));
                    setUlasan(resultSet.getString("ulasan"));
                }
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbsewa\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean bacaSewaRent(String Tlp, String KodeMobil){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "select * from tbsewa where tlp like '%"+Tlp+"%' and kodemobil like '%"+KodeMobil+"%' and status = 'Rent'";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                while(resultSet.next()){
                    setTlp(resultSet.getString("tlp"));
                    setKodeMobil(resultSet.getString("kodemobil"));
                    setTglMulai(resultSet.getString("tglmulai"));
                    setTglSelesai(resultSet.getString("tglselesai"));
                    setTotalBiaya(resultSet.getInt("totalbiaya"));
                    setStatus(resultSet.getString("status"));
                    setGambar(resultSet.getString("gambar"));
                    setUlasan(resultSet.getString("ulasan"));
                }
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbsewa\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean perbaruiStatus(){
        boolean adaKesalahan = false;
        Connection connection; 
 
        if ((connection = koneksi.getConnection()) != null){
            int jumlahSimpan=0;
            boolean simpan = false; 
            String SQLStatement="";
            PreparedStatement preparedStatement;
 
            try {  
                simpan = true;
                SQLStatement = "update tbsewa set status = ?, gambar = ?, ulasan = ? where tlp = ? and kodemobil = ?"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, status);
                    preparedStatement.setString(2, gambar);
                    preparedStatement.setString(3, ulasan);
                    preparedStatement.setString(4, tlp);
                    preparedStatement.setString(5, kodeMobil);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal memperbarui data penyewaan";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbsewa\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean bacaDataRent(int mulai, int jumlah){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "select tbsewa.tlp,tbsewa.kodemobil,tbcustomer.nama,tbmobil.namamobil,tbsewa.status from tbsewa join tbcustomer on tbsewa.tlp = tbcustomer.tlp join tbmobil on tbsewa.kodemobil = tbmobil.kodemobil where tbsewa.status = 'Rent' limit "+jumlah+" offset "+mulai+"";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                List<Object[][]> resultList = resultSetToList(resultSet);
                setList(convertListToArray(resultList));
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbsewa\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    private static List<Object[][]> resultSetToList(ResultSet resultSet) throws SQLException {
        List<Object[][]> resultList = new ArrayList<>();

        while (resultSet.next()) {
            // Retrieving values from ResultSet
            Object column1Value = resultSet.getObject("tlp");
            Object column2Value = resultSet.getObject("kodemobil");
            Object column3Value = resultSet.getObject("nama");
            Object column4Value = resultSet.getObject("namamobil");
            Object column5Value = resultSet.getObject("status");

            // Adding values to a 2D array
            Object[][] row = {{column1Value,column2Value,column3Value,column4Value,column5Value}};
            resultList.add(row);
        }

        return resultList;
    }
    
    private static Object[][] convertListToArray(List<Object[][]> listOfArrays) {
        int totalRows = 0;
        for (Object[][] array : listOfArrays) {
            totalRows += array.length;
        }

        Object[][] resultArray = new Object[totalRows][];

        int currentRow = 0;
        for (Object[][] array : listOfArrays) {
            for (Object[] row : array) {
                resultArray[currentRow++] = row;
            }
        }

        return resultArray;
    }
    
    public boolean cetakLaporanRent(String opsi, String tlp, String kota, String fileExt, String namaFile){
        boolean adaKesalahan = false;
        Connection connection;
        pdfasbytes = null;
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement;
            ResultSet resultSet = null;
                    
            try {
                Statement statement = connection.createStatement();
                
                SQLStatement = " SELECT tbcustomer.`tlp` AS tbcustomer_tlp, "
                        + " tbcustomer.`nama` AS tbcustomer_nama, "
                        + " tbcustomer.`kota` AS tbcustomer_kota, "
                        + " tbmobil.`kodemobil` AS tbmobil_kodemobil, "
                        + " tbmobil.`namamobil` AS tbmobil_namamobil, "
                        + " tbmobil.`tipemobil` AS tbmobil_tipemobil, "
                        + " tbmobil.`hargasewa` AS tbmobil_hargasewa, "
                        + " tbsewa.`tlp` AS tbsewa_tlp, "
                        + " tbsewa.`kodemobil` AS tbsewa_kodemobil, "
                        + " tbsewa.`tglmulai` AS tbsewa_tglmulai, "
                        + " tbsewa.`tglselesai` AS tbsewa_tglselesai, "
                        + " tbsewa.`status` AS tbsewa_status, "
                        + " tbsewa.`ulasan` AS tbsewa_ulasan "
                        + " FROM "
                        + " `tbcustomer` tbcustomer INNER JOIN `tbsewa` tbsewa ON tbcustomer.`tlp` = tbsewa.`tlp` "
                        + " INNER JOIN `tbmobil` tbmobil ON tbsewa.`kodemobil` = tbmobil.`kodemobil` "
                        + " WHERE tbsewa.`status`='Rent' ";
                
                if (opsi.equals("Telepon")){
                    SQLStatement = SQLStatement + " and tbcustomer.`tlp`='"+tlp+"'";
                } else if (opsi.equals("Kota")){
                    SQLStatement = SQLStatement + " and tbcustomer.`kota`='"+kota+"'";
                }
                
                SQLStatement = SQLStatement +" ORDER BY "
                        + " tbcustomer.`kota` ASC, "
                        + " tbcustomer.`nama` ASC, "
                        + " tbcustomer.`tlp` ASC";
                
                resultSet = statement.executeQuery(SQLStatement);
            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Tidak dapat membaca data\n"+ex;
            }
            
            if ((!adaKesalahan) && (resultSet != null)){
                try {
                    JasperDesign disain = JRXmlLoader.load(namaFile);
                    JasperReport sewaLaporan = JasperCompileManager.compileReport(disain);
                    JRResultSetDataSource resultSetDataSource = new JRResultSetDataSource(resultSet);
                    JasperPrint cetak = JasperFillManager.fillReport(sewaLaporan,new HashMap(),resultSetDataSource);
                    
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    
                    JRExporter exporter = null;
                    if (fileExt.equalsIgnoreCase("PDF")){
                        exporter = new JRPdfExporter();
                    } else if (fileExt.equalsIgnoreCase("XLSX")){
                        exporter = new JRXlsxExporter();
                    } else if (fileExt.equalsIgnoreCase("XLS")){
                        exporter = new JRXlsExporter();
                    } else if (fileExt.equalsIgnoreCase("DOCX")){
                        exporter = new JRDocxExporter();
                    } else if (fileExt.equalsIgnoreCase("ODT")){
                        exporter = new JROdtExporter();
                    } else if (fileExt.equalsIgnoreCase("RTF")){
                        exporter = new JRRtfExporter();
                    } else {
                        adaKesalahan = true;
                        pesan = "Format file dengan ektensi "+fileExt+" tidak terdaftar";
                    }
                    
                    if (!adaKesalahan && (exporter != null)){
                        exporter.setParameter(JRExporterParameter.JASPER_PRINT, cetak);
                        exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, byteArrayOutputStream);
                        exporter.exportReport();
                        pdfasbytes = byteArrayOutputStream.toByteArray();
                    }
                } catch (JRException ex) {
                    adaKesalahan = true;
                    pesan = "Tidak dapat mencetak laporan\n"+ex;
                }
            }
        }  else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
        
        return !adaKesalahan;
    }
    
    public boolean cetakLaporanReturn(String opsi, String tlp, String kota, String fileExt, String namaFile){
        boolean adaKesalahan = false;
        Connection connection;
        pdfasbytes = null;
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement;
            ResultSet resultSet = null;
                    
            try {
                Statement statement = connection.createStatement();
                
                SQLStatement = " SELECT tbcustomer.`tlp` AS tbcustomer_tlp, "
                        + " tbcustomer.`nama` AS tbcustomer_nama, "
                        + " tbcustomer.`kota` AS tbcustomer_kota, "
                        + " tbmobil.`kodemobil` AS tbmobil_kodemobil, "
                        + " tbmobil.`namamobil` AS tbmobil_namamobil, "
                        + " tbmobil.`tipemobil` AS tbmobil_tipemobil, "
                        + " tbmobil.`hargasewa` AS tbmobil_hargasewa, "
                        + " tbsewa.`tlp` AS tbsewa_tlp, "
                        + " tbsewa.`kodemobil` AS tbsewa_kodemobil, "
                        + " tbsewa.`tglmulai` AS tbsewa_tglmulai, "
                        + " tbsewa.`tglselesai` AS tbsewa_tglselesai, "
                        + " tbsewa.`status` AS tbsewa_status, "
                        + " tbsewa.`ulasan` AS tbsewa_ulasan "
                        + " FROM "
                        + " `tbcustomer` tbcustomer INNER JOIN `tbsewa` tbsewa ON tbcustomer.`tlp` = tbsewa.`tlp` "
                        + " INNER JOIN `tbmobil` tbmobil ON tbsewa.`kodemobil` = tbmobil.`kodemobil` "
                        + " WHERE tbsewa.`status`='Return' ";
                
                if (opsi.equals("Telepon")){
                    SQLStatement = SQLStatement + " and tbcustomer.`tlp`='"+tlp+"'";
                } else if (opsi.equals("Kota")){
                    SQLStatement = SQLStatement + " and tbcustomer.`kota`='"+kota+"'";
                }
                
                SQLStatement = SQLStatement +" ORDER BY "
                        + " tbcustomer.`kota` ASC, "
                        + " tbcustomer.`nama` ASC, "
                        + " tbcustomer.`tlp` ASC";
                
                resultSet = statement.executeQuery(SQLStatement);
            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Tidak dapat membaca data\n"+ex;
            }
            
            if ((!adaKesalahan) && (resultSet != null)){
                try {
                    JasperDesign disain = JRXmlLoader.load(namaFile);
                    JasperReport sewaLaporan = JasperCompileManager.compileReport(disain);
                    JRResultSetDataSource resultSetDataSource = new JRResultSetDataSource(resultSet);
                    JasperPrint cetak = JasperFillManager.fillReport(sewaLaporan,new HashMap(),resultSetDataSource);
                    
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    
                    JRExporter exporter = null;
                    if (fileExt.equalsIgnoreCase("PDF")){
                        exporter = new JRPdfExporter();
                    } else if (fileExt.equalsIgnoreCase("XLSX")){
                        exporter = new JRXlsxExporter();
                    } else if (fileExt.equalsIgnoreCase("XLS")){
                        exporter = new JRXlsExporter();
                    } else if (fileExt.equalsIgnoreCase("DOCX")){
                        exporter = new JRDocxExporter();
                    } else if (fileExt.equalsIgnoreCase("ODT")){
                        exporter = new JROdtExporter();
                    } else if (fileExt.equalsIgnoreCase("RTF")){
                        exporter = new JRRtfExporter();
                    } else {
                        adaKesalahan = true;
                        pesan = "Format file dengan ektensi "+fileExt+" tidak terdaftar";
                    }
                    
                    if (!adaKesalahan && (exporter != null)){
                        exporter.setParameter(JRExporterParameter.JASPER_PRINT, cetak);
                        exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, byteArrayOutputStream);
                        exporter.exportReport();
                        pdfasbytes = byteArrayOutputStream.toByteArray();
                    }
                } catch (JRException ex) {
                    adaKesalahan = true;
                    pesan = "Tidak dapat mencetak laporan\n"+ex;
                }
            }
        }  else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
        
        return !adaKesalahan;
    }
}
