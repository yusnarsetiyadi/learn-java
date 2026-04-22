/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JOptionPane;
import model.modelUsers;

public class controllerUsers {
    modelUsers modeluser = new modelUsers();
    
    public boolean CreateUser(javax.swing.JTextField nama,javax.swing.JTextField nim,javax.swing.JTextField tl){
        boolean ok;
        String Nama = nama.getText();
        String Nim = nim.getText();
        String Tl = tl.getText();
        boolean existing = modeluser.GetByNim(Nim);
        if ("".equals(Nama)||"".equals(Nim)||"".equals(Tl)){
            JOptionPane.showMessageDialog(null, "Mohon isi semua field");
            return ok=false;
        }else if (Nim.length()!=12||Tl.length()!=6){
            JOptionPane.showMessageDialog(null, "Mohon sesuaikan format NIM dan Tanggal Lahir");
            return ok=false;
        }else if (existing){
            JOptionPane.showMessageDialog(null, "NIM sudah terdaftar");
            return ok=false;
        }else{   
            boolean result = modeluser.CreateUser(Nama, Nim, Tl);
            if (result){
                JOptionPane.showMessageDialog(null, "Data Kamu Berhasil Disimpan");
                return ok=true;
            }else{
                JOptionPane.showMessageDialog(null, "Data Kamu Gagal disimpan");
                return ok=false;
            }
        }
    }
    
    public boolean Login(javax.swing.JTextField nim, javax.swing.JTextField tl){
        boolean ok;
        String[] result = modeluser.Login(nim.getText(), tl.getText());
        if (nim.getText().length()!=12||tl.getText().length()!=6){
            JOptionPane.showMessageDialog(null, "Silahkan login dengan nim dan tgl lahir kamu");
            return ok=false;
        }else if (!nim.getText().equals(result[0])){
            JOptionPane.showMessageDialog(null, "Username kamu salah");
            return ok=false;
        }else if (!tl.getText().equals(result[1])){
            JOptionPane.showMessageDialog(null, "Password kamu salah");
            return ok=false;
        }else{
            JOptionPane.showMessageDialog(null, "Kamu Berhasil Login");
            return ok=true;
        }
    }
}
