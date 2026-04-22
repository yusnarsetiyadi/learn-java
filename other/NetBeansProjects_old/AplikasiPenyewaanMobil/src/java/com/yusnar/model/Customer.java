/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.yusnar.model;

import com.yusnar.view.PesanDialog;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author yusna
 */
public class Customer {
    private String tlp, nama, jk, kota,password;
    private String pesan;
    private Object[][] list;
    private final Koneksi koneksi = new Koneksi();
    private final PesanDialog pesanDialog = new PesanDialog();

    public String getTlp() {
        return tlp;
    }

    public void setTlp(String tlp) {
        this.tlp = tlp;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJk() {
        return jk;
    }

    public void setJk(String jk) {
        this.jk = jk;
    }

    public String getKota() {
        return kota;
    }

    public void setKota(String kota) {
        this.kota = kota;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = pesan;
    }

    public Object[][] getList() {
        return list;
    }

    public void setList(Object[][] list) {
        this.list = list;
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
                SQLStatement = "insert into tbcustomer(tlp, nama, jk, kota, password) values (?,?,?,?,?)"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, tlp);
                    preparedStatement.setString(2, nama);
                    preparedStatement.setString(3, jk);
                    preparedStatement.setString(4, kota);
                    preparedStatement.setString(5, password);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal menyimpan data customer";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbcustomer\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean perbarui(String Nim){
        boolean adaKesalahan = false;
        Connection connection; 
 
        if ((connection = koneksi.getConnection()) != null){
            int jumlahSimpan=0;
            boolean simpan = false; 
            String SQLStatement="";
            PreparedStatement preparedStatement;
 
            try {  
                simpan = true;
                SQLStatement = "update tbcustomer set nama = ?, jk = ?, kota = ? where tlp = ?"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, nama);
                    preparedStatement.setString(2, jk);
                    preparedStatement.setString(3, kota);
                    preparedStatement.setString(4, tlp);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal memperbarui data customer";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbcustomer\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean baca(String TLP){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "select * from tbcustomer where tlp = '"+TLP+"'";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                while(resultSet.next()){
                    setTlp(resultSet.getString("tlp"));
                    setNama(resultSet.getString("nama"));
                    setJk(resultSet.getString("jk"));
                    setKota(resultSet.getString("kota"));
                    setPassword(resultSet.getString("password"));
                }
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbcustomer\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean hapus(String TLP){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "delete from tbcustomer where tlp = '"+TLP+"'";
                PreparedStatement pst = connection.prepareStatement(SQLStatement);
                pst.execute();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbcustomer\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean bacaData(int mulai, int jumlah){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";

            try {
                SQLStatement = "select tlp,nama from tbcustomer limit "+jumlah+" offset "+mulai+"";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                List<Object[][]> resultList = resultSetToList(resultSet);
                setList(convertListToArray(resultList));
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbcustomer\n"+ex+"\n"+SQLStatement;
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
            Object column2Value = resultSet.getObject("nama");

            // Adding values to a 2D array
            Object[][] row = {{column1Value, column2Value}};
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
}
