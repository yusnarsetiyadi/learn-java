/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import uts211011402186.koneksiDB;

/**
 *
 * @author yusna
 */
public class modelBuku {
    String KodeBuku="";
    String JudulBuku="";
    String Pengarang="";
    
    public boolean CreateBuku(String kode_buku,String judul_buku,String pengarang){
        boolean ok;
        try{
            String query = "INSERT INTO tbbuku_211011402186 VALUES('"+kode_buku+"','"+judul_buku+"','"+pengarang+"')";
                Connection conn = (Connection) koneksiDB.koneksiDB();
            PreparedStatement pst = conn.prepareStatement(query);
            pst.execute();
            return ok=true;
        }catch (HeadlessException | SQLException e){
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
            return ok=false;
        }
    }
    
    public ResultSet GetAllByKodeBuku(){
        ResultSet result = null;
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM tbbuku_211011402186 ORDER BY kode_buku ASC";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            return result=resultSet;
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetAllByJudulBuku(){
        ResultSet result = null;
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM tbbuku_211011402186 ORDER BY judul_buku ASC";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            return result=resultSet;
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public String[] FindById(String id){
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM tbbuku_211011402186 WHERE kode_buku='"+id+"' LIMIT 1";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                KodeBuku=resultSet.getString("kode_buku");
                JudulBuku=resultSet.getString("judul_buku");
                Pengarang=resultSet.getString("pengarang");
            }
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        String[] result = {KodeBuku,JudulBuku,Pengarang};
        return result;
    }
}
