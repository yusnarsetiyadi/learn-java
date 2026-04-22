/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import static app.main.UserLogin;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import model.modelPinjam;
import static utils.helper.getDateNow;
import static utils.helper.isDateAfterToday;
import static utils.helper.isDateValid;

public class controllerPinjam {
    private final modelPinjam modelpinjam = new modelPinjam();
    
    public boolean CreatePinjam(String buku_id,javax.swing.JTextField tgl_pengembalian){
        boolean ok;
        String user_id = UserLogin.get("userId");
        String pinjam_status = "Active";
        String today = getDateNow();
        String dateFormat = "yyyy-MM-dd";
        boolean dateOk = isDateValid(tgl_pengembalian.getText(),dateFormat);
        boolean dateAfterToday = isDateAfterToday(today,tgl_pengembalian.getText());
        if (dateOk==false){
            JOptionPane.showMessageDialog(null, "Format Tanggal Pengembalian Salah atau belum diisi");
            return ok=false;
        }else if (dateAfterToday==false){
            JOptionPane.showMessageDialog(null, "Tanggal pengembalian tidak boleh sama atau kurang dari hari ini");
            return ok=false;
        }else{
            boolean result = modelpinjam.CreatePinjaman(user_id, buku_id, pinjam_status, today, tgl_pengembalian.getText());
            if (result){
                JOptionPane.showMessageDialog(null, "Berhasil Membuat Pinjaman Buku");
                return ok=true;
            }else{
                JOptionPane.showMessageDialog(null, "Gagal Membuat Pinjaman Buku");
                return ok=false;
            }
        }
    }
    
    public ResultSet GetAll(String id){
        return modelpinjam.GetAllByUserId(id);
    }
    
    public ResultSet GetAllWithSearch(javax.swing.JTextField nama_buku){
        String id=UserLogin.get("userId");
        if (nama_buku==null){
            nama_buku.setText("");
        }
        ResultSet result = modelpinjam.GetAllByUserIdWithSearch(id, nama_buku.getText());
        return result;
    }
    
    public String[] FindPinjamById(String pinjam_id){
        return modelpinjam.FindById(pinjam_id);
    }
    
    public boolean UpdateStatusPeminjaman(){
        return modelpinjam.UpdateStatusExpired();
    }
}
