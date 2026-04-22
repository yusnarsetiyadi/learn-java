/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package penjualanrumahyusnarsetiyadi;

import java.sql.*;
import javax.swing.*;
/**
 *
 * @author yusna
 */
public class connectionDB {
    private static Connection mysqlConnect;
    public static Connection koneksiDB() throws SQLException{
        if (mysqlConnect==null){
            try{
                String DB = "jdbc:mysql://localhost:3307/db_penjualanrumah";
                String user = "root";
                String pass = "";
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                mysqlConnect=(Connection)DriverManager.getConnection(DB,user,pass);
            }catch(SQLException e){
                JOptionPane.showMessageDialog(null, "koneksi gagal");
            }
        }return mysqlConnect;
    }
}
