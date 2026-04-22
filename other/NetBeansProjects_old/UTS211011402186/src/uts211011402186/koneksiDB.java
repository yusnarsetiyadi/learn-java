/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts211011402186;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author yusna
 */
public class koneksiDB {
    private static Connection mysqlConnect;
    public static Connection koneksiDB() throws SQLException{
        if (mysqlConnect==null){
            try{
                String DB = "jdbc:mysql://localhost:3307/dbbuku_211011402186";
                String user = "root";
                String pass = "";
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                mysqlConnect=(Connection)DriverManager.getConnection(DB,user,pass);
            }catch(SQLException e){
                JOptionPane.showMessageDialog(null, "Gagal membuat koneksi ke database, lihat file koneksiDB.java");
                System.out.print(e);
            }
        }return mysqlConnect;
    }
}
