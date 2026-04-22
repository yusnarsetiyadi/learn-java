/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javaapplication1.connectionDB;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.prefs.Preferences;

public class modelPemesanan {
    Preferences prefs = Preferences.userRoot().node("MyApp");
    String admin = prefs.get("id", "");
    
    public boolean CreatePemesanan(String nama_pemesan,String area,String tipe_rumah,String luas_tanah,String harga,String lama_cicilan,String cicilan_per_bulan){
        boolean ok;
        try{
            String id = generateKodePemesanan();
            String query = "insert into pemesanan values('"+id+"','"+nama_pemesan+"','"+area+"','"+tipe_rumah+"','"+luas_tanah+"','"+harga+"','"+lama_cicilan+"','"+cicilan_per_bulan+"','"+admin+"')";
                Connection conn = (Connection) connectionDB.koneksiDB();
            PreparedStatement pst = conn.prepareStatement(query);
            pst.execute();
            return ok=true;
        }catch (HeadlessException | SQLException e){
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
            return ok=false;
        }
    }
    
    public ResultSet GetAll(){
        ResultSet result = null;
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String query = "SELECT * FROM pemesanan WHERE user = '"+admin+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            result =resultSet;
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetSumHarga(){
        ResultSet result = null;
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String querySumHarga = "SELECT sum(harga) as 'total' FROM pemesanan WHERE user = '"+admin+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSetSumHarga = statement.executeQuery(querySumHarga);
            result=resultSetSumHarga;
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetCountPemesanan(){
        ResultSet result = null;
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String queryCount = "SELECT count(*) as 'jumlah' FROM pemesanan WHERE user = '"+admin+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSetCount = statement.executeQuery(queryCount);
            result=resultSetCount;
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetAllWithSearch(String nama_pemesan,String area){
        String param_nama_pemesan="%"+nama_pemesan+"%";
        String param_area="%"+area+"%";
        ResultSet result = null;
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String query = "SELECT * FROM pemesanan WHERE nama_pemesan LIKE '"+param_nama_pemesan+"' AND area LIKE '"+param_area+"' AND user = '"+admin+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            result =resultSet;
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetSumHargaWithSearch(String nama_pemesan,String area){
        String param_nama_pemesan="%"+nama_pemesan+"%";
        String param_area="%"+area+"%";
        ResultSet result = null;
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String querySumHarga = "SELECT sum(harga) as 'total' FROM pemesanan WHERE nama_pemesan LIKE '"+param_nama_pemesan+"' AND area LIKE '"+param_area+"' AND user = '"+admin+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSetSumHarga = statement.executeQuery(querySumHarga);
            result=resultSetSumHarga;
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetCountPemesananWithSearch(String nama_pemesan,String area){
        String param_nama_pemesan="%"+nama_pemesan+"%";
        String param_area="%"+area+"%";
        ResultSet result = null;
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String queryCount = "SELECT count(*) as 'jumlah' FROM pemesanan WHERE nama_pemesan LIKE '"+param_nama_pemesan+"' AND area LIKE '"+param_area+"' AND user = '"+admin+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSetCount = statement.executeQuery(queryCount);
            result=resultSetCount;
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public String generateKodePemesanan() {
        String prefix = "DAF";
        StringBuilder randomNumbers = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            int digit = (int)(Math.random() * 10); // random angka 0-9
            randomNumbers.append(digit);
        }

        return prefix + randomNumbers.toString();
    }
    
    public boolean DeleteById(String id) {
        boolean ok = false;
        try {
            Connection conn = (Connection) connectionDB.koneksiDB();
            String query = "DELETE FROM pemesanan WHERE id = ? AND user = '"+admin+"'";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, id);

            int affectedRows = pst.executeUpdate();
            if (affectedRows > 0) {
                ok = true;
            }
        } catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return ok;
    }
    
    public boolean UpdateById(String id, String nama_pemesan, String area, String tipe_rumah, String luas_tanah, String harga, String lama_cicilan, String cicilan_per_bulan) {
        boolean ok;
        try {
            String query = "UPDATE pemesanan SET nama_pemesan = ?, area = ?, tipe_rumah = ?, luas_tanah = ?, harga = ?, lama_cicilan = ?, cicilan_per_bulan = ? WHERE id = ? AND user = '"+admin+"'";
            Connection conn = (Connection) connectionDB.koneksiDB();
            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, nama_pemesan);
            pst.setString(2, area);
            pst.setString(3, tipe_rumah);
            pst.setString(4, luas_tanah);
            pst.setString(5, harga);
            pst.setString(6, lama_cicilan);
            pst.setString(7, cicilan_per_bulan);
            pst.setString(8, id);

            pst.executeUpdate();
            return ok = true;
        } catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
            return ok = false;
        }
    }
    
    public ResultSet GetById(String id) {
        ResultSet result = null;
        try {
            Connection conn = (Connection) connectionDB.koneksiDB();
            String query = "SELECT * FROM pemesanan WHERE id = ? AND user = '"+admin+"'";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, id);
            result = pst.executeQuery();
        } catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
}
