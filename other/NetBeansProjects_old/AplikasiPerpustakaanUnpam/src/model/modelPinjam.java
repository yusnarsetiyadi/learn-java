/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import database.koneksiDB;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import static utils.helper.generateNextNumber;

public class modelPinjam {
    String PinjamId="";
    String Status="";
    String Mulai="";
    String Selesai="";
    String BukuNama="";
    
    public boolean UpdateStatusExpired(){
        String status="Expired";
        boolean ok;
        try{
            String query = "UPDATE pinjam SET pinjam_status='"+status+"' WHERE pinjam_selesai < CURDATE()";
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
    
    public boolean CreatePinjaman(String user_id,String buku_id,String status,String mulai,String selesai){
        boolean ok;
        int pinjam_id = generateNextNumber();
        try{
            String query = "INSERT INTO pinjam VALUES('"+pinjam_id+"','"+user_id+"','"+buku_id+"','"+status+"','"+mulai+"','"+selesai+"')";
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
    
    public ResultSet GetAllByUserId(String id){
        ResultSet result=null;
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT pinjam.pinjam_id,buku.buku_nama,pinjam.pinjam_status FROM pinjam JOIN buku ON pinjam.buku_id = buku.buku_id WHERE pinjam.user_id='"+id+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            result=resultSet;
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return result;
    }
    
    public ResultSet GetAllByUserIdWithSearch(String id,String nama_buku){
        ResultSet result=null;
        String param_buku = "%"+nama_buku+"%";
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT pinjam.pinjam_id,buku.buku_nama,pinjam.pinjam_status FROM pinjam JOIN buku ON pinjam.buku_id = buku.buku_id WHERE pinjam.user_id='"+id+"' AND buku.buku_nama LIKE '"+param_buku+"'";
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
            String query = "SELECT pinjam.pinjam_id,buku.buku_nama,pinjam.pinjam_status,pinjam.pinjam_mulai,pinjam.pinjam_selesai FROM pinjam JOIN buku ON pinjam.buku_id = buku.buku_id WHERE pinjam_id='"+id+"' LIMIT 1";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                PinjamId=resultSet.getString("pinjam_id");
                BukuNama=resultSet.getString("buku_nama");
                Status=resultSet.getString("pinjam_status");
                Mulai=resultSet.getString("pinjam_mulai");
                Selesai=resultSet.getString("pinjam_selesai");
            }
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        String[] result = {PinjamId,BukuNama,Status,Mulai,Selesai};
        return result;
    }
}
