/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import database.koneksiDB;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class modelBuku {
    String Id="";
    String Nama="";
    String Penerbit="";
    String Penulis="";
    String IsDelete="";
    
    public ResultSet GetAllWithSearch(String nama,String penerbit,String penulis){
        String param_nama = "%"+nama+"%";
        String param_penerbit = "%"+penerbit+"%";
        String param_penulis = "%"+penulis+"%";
        ResultSet result = null;
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM buku WHERE buku_nama LIKE '"+param_nama+"' AND buku_penerbit LIKE '"+param_penerbit+"' AND buku_penulis LIKE '"+param_penulis+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            result=resultSet;
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetAll(){
        ResultSet result = null;
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM buku";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            result=resultSet;
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public String[] FindById(String id){
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM buku WHERE buku_id='"+id+"' LIMIT 1";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                Id=resultSet.getString("buku_id");
                Nama=resultSet.getString("buku_nama");
                Penerbit=resultSet.getString("buku_penerbit");
                Penulis=resultSet.getString("buku_penulis");
                IsDelete=resultSet.getString("is_delete");
            }
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        String[] result = {Id,Nama,Penerbit,Penulis,IsDelete};
        return result;
    }
    
    public ResultSet GetAllWithSearchBukuNamaOnly(String nama){
        String param_nama = "%"+nama+"%";
        ResultSet result = null;
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM buku WHERE buku_nama LIKE '"+param_nama+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            result=resultSet;
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
}
