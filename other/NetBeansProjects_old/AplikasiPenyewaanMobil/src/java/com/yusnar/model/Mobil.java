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
public class Mobil {
    private String kodeMobil, namaMobil, tipeMobil;
    private int hargaSewa;
    private String pesan;
    private Object[][] list;
    private final Koneksi koneksi = new Koneksi();
    private final PesanDialog pesanDialog = new PesanDialog();

    public String getKodeMobil() {
        return kodeMobil;
    }

    public void setKodeMobil(String kodeMobil) {
        this.kodeMobil = kodeMobil;
    }

    public String getNamaMobil() {
        return namaMobil;
    }

    public void setNamaMobil(String namaMobil) {
        this.namaMobil = namaMobil;
    }

    public String getTipeMobil() {
        return tipeMobil;
    }

    public void setTipeMobil(String tipeMobil) {
        this.tipeMobil = tipeMobil;
    }

    public int getHargaSewa() {
        return hargaSewa;
    }

    public void setHargaSewa(int hargaSewa) {
        this.hargaSewa = hargaSewa;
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
            Statement sta;
            String SQLStatement="";
 
            try {
                simpan = true;
                SQLStatement = "insert into tbmobil values ('"+ kodeMobil +"','"+namaMobil+"','"+tipeMobil+"',"+hargaSewa+")";
                sta = connection.createStatement();
                jumlahSimpan = sta.executeUpdate(SQLStatement);
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmobil\n"+ex+"\n"+SQLStatement;
            }
 
            if (simpan) {
                if (jumlahSimpan < 1){
                    adaKesalahan = true;
                    pesan = "Gagal menyimpan data mobil";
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
                SQLStatement = "update tbmobil set namamobil = ?, tipemobil = ?, hargasewa = ? where kodemobil = ?"; 
                preparedStatement = 
                    connection.prepareStatement(SQLStatement); 
                    preparedStatement.setString(1, namaMobil);
                    preparedStatement.setString(2, tipeMobil);
                    preparedStatement.setInt(3, hargaSewa);
                    preparedStatement.setString(4, kodeMobil);

                jumlahSimpan = 
                preparedStatement.executeUpdate();
                if (simpan) {
                    if (jumlahSimpan < 1){
                        adaKesalahan = true; 
                        pesan = "Gagal memperbarui data mobil";
                    }  
                }
 
                preparedStatement.close();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmobil\n"+ex+"\n"+SQLStatement;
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
                SQLStatement = "select * from tbmobil where kodemobil = '"+KODE+"'";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                while(resultSet.next()){
                    setKodeMobil(resultSet.getString("kodemobil"));
                    setNamaMobil(resultSet.getString("namamobil"));
                    setTipeMobil(resultSet.getString("tipemobil"));
                    setHargaSewa(resultSet.getInt("hargasewa"));
                }
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmobil\n"+ex+"\n"+SQLStatement;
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
                SQLStatement = "delete from tbmobil where kodemobil = '"+KODE+"'";
                PreparedStatement pst = connection.prepareStatement(SQLStatement);
                pst.execute();
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmobil\n"+ex+"\n"+SQLStatement;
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
                SQLStatement = "select kodemobil,namamobil from tbmobil limit "+jumlah+" offset "+mulai+"";
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(SQLStatement);
                List<Object[][]> resultList = resultSetToList(resultSet);
                setList(convertListToArray(resultList));
                connection.close();
            }catch (SQLException ex){
                adaKesalahan = true;
                pesan = "Tidak dapat membuka tabel tbmobil\n"+ex+"\n"+SQLStatement;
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
            Object column1Value = resultSet.getObject("kodemobil");
            Object column2Value = resultSet.getObject("namamobil");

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
