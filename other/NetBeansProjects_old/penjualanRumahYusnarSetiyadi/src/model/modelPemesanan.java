/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import AplikasiPemesananRumah.connectionDB;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.Statement;

public class modelPemesanan {
    public boolean CreatePemesanan(String nama_pemesan,String area,String tipe_rumah,String luas_tanah,String harga,String lama_cicilan,String cicilan_per_bulan){
        boolean ok;
        try{
            String query = "insert into pemesanan values('"+nama_pemesan+"','"+area+"','"+tipe_rumah+"','"+luas_tanah+"','"+harga+"','"+lama_cicilan+"','"+cicilan_per_bulan+"')";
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
            String query = "SELECT * FROM pemesanan";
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
            String querySumHarga = "SELECT sum(harga) as 'total' FROM pemesanan";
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
            String queryCount = "SELECT count(*) as 'jumlah' FROM pemesanan";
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
            String query = "SELECT * FROM pemesanan WHERE nama_pemesan LIKE '"+param_nama_pemesan+"' AND area LIKE '"+param_area+"'";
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
            String querySumHarga = "SELECT sum(harga) as 'total' FROM pemesanan WHERE nama_pemesan LIKE '"+param_nama_pemesan+"' AND area LIKE '"+param_area+"'";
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
            String queryCount = "SELECT count(*) as 'jumlah' FROM pemesanan WHERE nama_pemesan LIKE '"+param_nama_pemesan+"' AND area LIKE '"+param_area+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSetCount = statement.executeQuery(queryCount);
            result=resultSetCount;
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
}
