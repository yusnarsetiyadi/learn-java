/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JOptionPane;
import model.modelPemesanan;
import java.sql.ResultSet;

public class controllerPemesanan {
    modelPemesanan modelpemesanan = new modelPemesanan();
    
    public boolean CreatePemesanan(String nama_pemesan,String area,String tipe_rumah,String luas_tanah,String harga,String lama_cicilan,String cicilan_per_bulan,javax.swing.JCheckBox setuju){
        boolean ok;
        if ("".equals(nama_pemesan)){
            JOptionPane.showMessageDialog(null, "Mohon Lengkapi Field Nama Pemesan");
            return ok=false;
        }else if (setuju.isSelected()!=true){
            JOptionPane.showMessageDialog(null, "Mohon Setujui Formulir Penjualan Rumah");
            return ok=false;
        }else if ("".equals(cicilan_per_bulan)){
            JOptionPane.showMessageDialog(null, "Mohon Proses Data Terlebih Dahulu");
            return ok=false;
        }else{
            boolean result = modelpemesanan.CreatePemesanan(nama_pemesan, area, tipe_rumah, luas_tanah, harga, lama_cicilan, cicilan_per_bulan);
            if (result){
                JOptionPane.showMessageDialog(null, "Data Kamu Berhasil Disimpan");
                return ok=true;
            }else{
                JOptionPane.showMessageDialog(null, "Data Kamu Gagal disimpan");
                return ok=false;
            }
        }
    }
    
    public ResultSet GetAll(){
        return modelpemesanan.GetAll();
    }
    
    public ResultSet GetSumHarga(){
        return modelpemesanan.GetSumHarga();
    }
    
    public ResultSet GetCountPemesanan(){
        return modelpemesanan.GetCountPemesanan();
    }
    
    public ResultSet GetAllWithSearch(javax.swing.JTextField nama_pemesan,javax.swing.JTextField area){
        return modelpemesanan.GetAllWithSearch(nama_pemesan.getText(), area.getText());
    }
    
    public ResultSet GetSumHargaWithSearch(javax.swing.JTextField nama_pemesan,javax.swing.JTextField area){
        return modelpemesanan.GetSumHargaWithSearch(nama_pemesan.getText(), area.getText());
    }
    
    public ResultSet GetCountPemesananWithSearch(javax.swing.JTextField nama_pemesan,javax.swing.JTextField area){
        return modelpemesanan.GetCountPemesananWithSearch(nama_pemesan.getText(), area.getText());
    }
    
    public boolean DeletePemesanan(String id){
        return modelpemesanan.DeleteById(id);
    }
    
    public boolean UpdatePemesanan(String id,String nama_pemesan,String area,String tipe_rumah,String luas_tanah,String harga,String lama_cicilan,String cicilan_per_bulan,javax.swing.JCheckBox setuju){
        boolean ok;
        if ("".equals(nama_pemesan)){
            JOptionPane.showMessageDialog(null, "Mohon Lengkapi Field Nama Pemesan");
            return ok=false;
        }else if (setuju.isSelected()!=true){
            JOptionPane.showMessageDialog(null, "Mohon Setujui Formulir Penjualan Rumah");
            return ok=false;
        }else if ("".equals(cicilan_per_bulan)){
            JOptionPane.showMessageDialog(null, "Mohon Proses Data Terlebih Dahulu");
            return ok=false;
        }else{
            boolean result = modelpemesanan.UpdateById(id,nama_pemesan, area, tipe_rumah, luas_tanah, harga, lama_cicilan, cicilan_per_bulan);
            if (result){
                JOptionPane.showMessageDialog(null, "Data Kamu Berhasil Diperbarui");
                return ok=true;
            }else{
                JOptionPane.showMessageDialog(null, "Data Kamu Gagal diperbarui");
                return ok=false;
            }
        }
    }
    
    public ResultSet GetById(String id){
        return modelpemesanan.GetById(id);
    }
}
