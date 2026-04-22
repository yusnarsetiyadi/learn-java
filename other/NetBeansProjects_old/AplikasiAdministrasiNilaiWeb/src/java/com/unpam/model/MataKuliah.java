/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unpam.model;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.unpam.view.PesanDialog;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author yusna
 */
public class MataKuliah {
    private String kodeMataKuliah, namaMataKuliah;
    private int jumlahSks;
    private String pesan;
    private Object[][] list;
    private final Koneksi koneksi = new Koneksi();
    private final PesanDialog pesanDialog = new PesanDialog();
    
    public String getKodeMataKuliah() {
        return kodeMataKuliah;
    }
 
    public void setKodeMataKuliah(String kodeMataKuliah) {
        this.kodeMataKuliah = kodeMataKuliah;
    }
    
    public String getNamaMataKuliah() {
        return namaMataKuliah;
    }
    
    public void setNamaMataKuliah(String namaMataKuliah) {
        this.namaMataKuliah = namaMataKuliah;
    }
 
    public int getJumlahSks() {
        return jumlahSks;
    }
 
    public void setJumlahSks(int jumlahSks) {
        this.jumlahSks = jumlahSks;
    }
 
    public String getPesan() {
        return pesan;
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
            Statement sta;
            String SQLStatement="";
 
            try {
                simpan = true;
                SQLStatement = "insert into tbmatakuliah values ('"+ kodeMataKuliah +"','"+namaMataKuliah+"',"+ jumlahSks +")";
                sta = connection.createStatement();
                jumlahSimpan = sta.executeUpdate(SQLStatement);
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmahasiswa\n"+ex+"\n"+SQLStatement;
            }
 
            if (simpan) {
                if (jumlahSimpan < 1){
                    adaKesalahan = true;
                    pesan = "Gagal menyimpan data mata kuliah";
                }
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean perbarui(String Kode){
        boolean adaKesalahan = false;
        Connection connection; 
 
        if ((connection = koneksi.getConnection()) != null){
            int jumlahSimpan=0;
            boolean simpan = false; 
            String SQLStatement="";
            PreparedStatement preparedStatement;
 
            try {  
                simpan = true;
                SQLStatement = "update tbmatakuliah set kodematakuliah = ?, namamatakuliah = ?, jumlahsks = ? where kodematakuliah = ?"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, kodeMataKuliah);
                    preparedStatement.setString(2, namaMataKuliah);
                    preparedStatement.setInt(3, jumlahSks);
                    preparedStatement.setString(4, kodeMataKuliah);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal memperbarui data mata kuliah";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmatakuliah\n"+ex+"\n"+SQLStatement;
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n"+koneksi.getPesanKesalahan();
        }
 
        return !adaKesalahan;
    }
    
    public boolean baca(String KODE){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "select * from tbmatakuliah where kodematakuliah = '"+KODE+"'";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                while(resultSet.next()){
                    setKodeMataKuliah(resultSet.getString("kodematakuliah"));
                    setNamaMataKuliah(resultSet.getString("namamatakuliah"));
                    setJumlahSks(resultSet.getInt("jumlahsks"));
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
    
    public boolean hapus(String KODE){
        boolean adaKesalahan = false;
        Connection connection; 
        
        if ((connection = koneksi.getConnection()) != null){
            String SQLStatement="";
 
            try {
                SQLStatement = "delete from tbmatakuliah where kodematakuliah = '"+KODE+"'";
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
                SQLStatement = "select kodematakuliah,namamatakuliah from tbmatakuliah limit "+jumlah+" offset "+mulai+"";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                List<Object[][]> resultList = resultSetToList(resultSet);
                setList(convertListToArray(resultList));
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmatakuliah\n"+ex+"\n"+SQLStatement;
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
            Object column1Value = resultSet.getObject("kodematakuliah");
            Object column2Value = resultSet.getObject("namamatakuliah");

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
