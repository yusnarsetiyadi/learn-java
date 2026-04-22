/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javaapplication1.connectionDB;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class modelUsers {
    String Nim="";
    String Tl="";
    
    public boolean CreateUser(String nama,String nim,String tl){
        boolean ok;
        try{
            String query = "insert into users values('"+nama+"','"+nim+"','"+tl+"')";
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
    
    public String[] Login(String nim,String tl){
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String query = "SELECT * FROM users WHERE nim='"+nim+"' AND tgllahir='"+tl+"' LIMIT 1";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                Nim=resultSet.getString("nim");
                Tl=resultSet.getString("tgllahir");
            }
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        String[] result = {Nim,Tl};
        return result;
    }
    
    public boolean GetByNim(String nim){
        boolean exist = false;
        try{
            Connection conn = (Connection) connectionDB.koneksiDB();
            String query = "SELECT * FROM users WHERE nim='"+nim+"' LIMIT 1";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                exist=true;
            }
        }catch (SQLException e) {
            System.out.print(e);
            JOptionPane.showMessageDialog(null, e);
        }
        return exist;
    }
}
