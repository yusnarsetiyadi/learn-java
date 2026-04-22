/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unpam.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.unpam.view.PesanDialog;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author yusna
 */
public class Mahasiswa {
    private String nim, nama, kelas, password;
    private int semester;
    private String pesan;
    private Object[][] list;
    private final Koneksi koneksi = new Koneksi();
    private final PesanDialog pesanDialog = new PesanDialog();
    
    public String getNim() {
        return nim;
    }
 
    public void setNim(String nim) {
        this.nim = nim;
    }
    
    public String getNama() {
        return nama;
    }
 
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getKelas() {
        return kelas;
    }
 
    public void setKelas(String kelas) {
        this.kelas = kelas;
    }
    
    public int getSemester() {
        return semester;
    }
 
    public void setSemester(int semester) {
        this.semester = semester;
    }
 
    public String getPesan() {
        return pesan;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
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
                SQLStatement = "insert into tbmahasiswa(nim, nama, semester, kelas, password) values (?,?,?,?,?)"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, nim);
                    preparedStatement.setString(2, nama);
                    preparedStatement.setInt(3, semester);
                    preparedStatement.setString(4, kelas);
                    preparedStatement.setString(5, password);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal menyimpan data mahasiswa";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmahasiswa\n"+ex+"\n"+SQLStatement;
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
                SQLStatement = "update tbmahasiswa set nama = ?, semester = ?, kelas = ? where nim = ?"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, nama);
                    preparedStatement.setInt(2, semester);
                    preparedStatement.setString(3, kelas);
                    preparedStatement.setString(4, nim);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal memperbarui data mahasiswa";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmahasiswa\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean baca(String NIM){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "select * from tbmahasiswa where nim = '"+NIM+"'";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                while(resultSet.next()){
                    setNim(resultSet.getString("nim"));
                    setNama(resultSet.getString("nama"));
                    setSemester(resultSet.getInt("semester"));
                    setKelas(resultSet.getString("kelas"));
                    setPassword(resultSet.getString("password"));
                }
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmahasiswa\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean hapus(String NIM){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "delete from tbmahasiswa where nim = '"+NIM+"'";
                PreparedStatement pst = connection.prepareStatement(SQLStatement);
                pst.execute();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmahasiswa\n"+ex+"\n"+SQLStatement;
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
                SQLStatement = "select nim,nama from tbmahasiswa limit "+jumlah+" offset "+mulai+"";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                List<Object[][]> resultList = resultSetToList(resultSet);
                setList(convertListToArray(resultList));
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmahasiswa\n"+ex+"\n"+SQLStatement;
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
            Object column1Value = resultSet.getObject("nim");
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