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

public class modelUser {
    String Id="";
    String Nama="";
    String Nim="";
    String Password="";
    String Tlp="";
    
    public String[] Login(String nim,String password){
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM users WHERE user_nim='"+nim+"' AND user_password='"+password+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                Id=resultSet.getString("user_id");
                Nama=resultSet.getString("user_nama");
                Nim=resultSet.getString("user_nim");
                Password=resultSet.getString("user_password");
                Tlp=resultSet.getString("user_tlp");
            }
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        String[] result = {Id,Nama,Nim,Password,Tlp};
        return result;
    }
    
    public String[] FindByNIM(String nim){
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM users WHERE user_nim='"+nim+"'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                Id=resultSet.getString("user_id");
                Nama=resultSet.getString("user_nama");
                Nim=resultSet.getString("user_nim");
                Password=resultSet.getString("user_password");
                Tlp=resultSet.getString("user_tlp");
            }
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        String[] result = {Id,Nama,Nim,Password,Tlp};
        return result;
    }
    
    public boolean CreateUser(String nama,String nim,String tlp,String password){
        boolean ok;
        int user_id = generateNextNumber();
        try{
            String query = "INSERT INTO users VALUES('"+user_id+"','"+nama+"','"+nim+"','"+tlp+"','"+password+"')";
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
    
    public String[] FindById(String id){
        try{
            Connection conn = (Connection) koneksiDB.koneksiDB();
            String query = "SELECT * FROM users WHERE user_id='"+id+"' LIMIT 1";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                Id=resultSet.getString("user_id");
                Nama=resultSet.getString("user_nama");
                Nim=resultSet.getString("user_nim");
                Password=resultSet.getString("user_password");
                Tlp=resultSet.getString("user_tlp");
            }
        }catch (HeadlessException | SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        String[] result = {Id,Nama,Nim,Password,Tlp};
        return result;
    }
    
    public boolean UpdateUser(String id,String nama,String nim,String tlp,String password){
        boolean ok;
        try{
            String query = "UPDATE users SET user_nama='"+nama+"',user_nim='"+nim+"',user_tlp='"+tlp+"',user_password='"+password+"' WHERE user_id='"+id+"'";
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
}
