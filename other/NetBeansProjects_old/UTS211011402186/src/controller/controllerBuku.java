/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JOptionPane;
import model.modelBuku;
import java.sql.ResultSet;

/**
 *
 * @author yusna
 */
public class controllerBuku {
    private final modelBuku modelbuku = new modelBuku();
    
    public boolean CreateBuku(javax.swing.JTextField kode_buku,javax.swing.JTextField judul_buku,javax.swing.JTextField pengarang){
        boolean ok;
        String KodeBuku = kode_buku.getText();
        String JudulBuku = judul_buku.getText();
        String Pengarang = pengarang.getText();
        boolean result = modelbuku.CreateBuku(KodeBuku, JudulBuku, Pengarang);
        if (result){
            JOptionPane.showMessageDialog(null, "Berhasil Simpan Data Buku");
            return ok=true;
        }else{
            JOptionPane.showMessageDialog(null, "Gagal Simpan Data Buku");
            return ok=false;
        }
    }
    
    public ResultSet GetAllByKodeBuku(){
        ResultSet result = modelbuku.GetAllByKodeBuku();
        return result;
    }
    
    public ResultSet GetAllByJudulBuku(){
        ResultSet result = modelbuku.GetAllByJudulBuku();
        return result;
    }
    
    public String[] FindById(String kode_buku){
        return modelbuku.FindById(kode_buku);
    }
}
