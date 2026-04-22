/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import static app.main.UserLogin;
import javax.swing.JOptionPane;
import model.modelUser;
import static utils.helper.isNumeric;

public class controllerUser {
    private final modelUser modeluser = new modelUser();
    
    public boolean Login(javax.swing.JTextField nim, javax.swing.JPasswordField password){
        boolean ok;
        String NIM = nim.getText();
        String Password = new String(password.getPassword());
        if (NIM.length()!=12){
            JOptionPane.showMessageDialog(null, "Format NIM Salah");
            nim.setText("");
            return ok=false;
        }else if(Password.length()<8){
            JOptionPane.showMessageDialog(null, "Password setidaknya terdiri dari 8 karakter");
            password.setText("");
            return ok=false;
        }
        
        String[] result = modeluser.Login(NIM, Password);
        if (result[2]==""||result[3]==""){
            JOptionPane.showMessageDialog(null, "NIM atau Password salah");
            return ok=false;
        }else{
            JOptionPane.showMessageDialog(null, "Berhasil Masuk");
            UserLogin.put("userLogin", "y");
            UserLogin.put("userId", result[0]);
            UserLogin.put("userNama", result[1]);
            return ok=true;
        }
    }
    
    public boolean CreateUser(javax.swing.JTextField nama,javax.swing.JTextField nim,javax.swing.JTextField tlp,javax.swing.JPasswordField password){
        boolean ok;
        String Nama = nama.getText();
        String NIM = nim.getText();
        String TLP = tlp.getText();
        String Password = new String(password.getPassword());
        boolean checkNim = isNumeric(NIM);
        boolean checkTlp = isNumeric(TLP);
        String[] userExist=modeluser.FindByNIM(NIM);
        if (Nama.length()==0||NIM.length()==0||TLP.length()==0||Password.length()==0){
            JOptionPane.showMessageDialog(null, "Semua field harus diisi");
            return ok=false;
        }else if (NIM.length()<12||NIM.length()>12||checkNim==false){
            JOptionPane.showMessageDialog(null, "Format NIM tidak sesuai");
            nim.setText("");
            return ok=false;
        }else if(!"".equals(userExist[2])){
            JOptionPane.showMessageDialog(null, "NIM anda sudah terdaftar");
            nim.setText("");
            return ok=false;
        }else if(checkTlp==false){
            JOptionPane.showMessageDialog(null, "Format Telepon tidak sesuai");
            tlp.setText("");
            return ok=false;
        }else if(Password.length()<8){
            JOptionPane.showMessageDialog(null, "Password setidaknya terdiri dari 8 karakter");
            password.setText("");
            return ok=false;
        }else{
            boolean result = modeluser.CreateUser(Nama, NIM, TLP, Password);
            if (result){
                JOptionPane.showMessageDialog(null, "Berhasil Daftar");
                return ok=true;
            }else{
                JOptionPane.showMessageDialog(null, "Gagal Daftar");
                return ok=false;
            }
        }
    }
    
    public boolean UpdateUser(javax.swing.JTextField nama,javax.swing.JTextField nim,javax.swing.JTextField tlp,javax.swing.JPasswordField password){
        boolean ok;
        String Nama = nama.getText();
        String NIM = nim.getText();
        String TLP = tlp.getText();
        String Password = new String(password.getPassword());
        boolean checkNim = isNumeric(NIM);
        boolean checkTlp = isNumeric(TLP);
        if (NIM.length()<12||NIM.length()>12||checkNim==false){
            JOptionPane.showMessageDialog(null, "Format NIM tidak sesuai");
            nim.setText("");
            return ok=false;
        }else if(checkTlp==false){
            JOptionPane.showMessageDialog(null, "Format Telepon tidak sesuai");
            tlp.setText("");
            return ok=false;
        }else if(Password.length()<8){
            JOptionPane.showMessageDialog(null, "Password setidaknya terdiri dari 8 karakter");
            password.setText("");
            return ok=false;
        }else{
            String user_id = UserLogin.get("userId");
            boolean result = modeluser.UpdateUser(user_id,Nama, NIM, TLP, Password);
            if (result){
                JOptionPane.showMessageDialog(null, "Berhasil Update Profil");
                return ok=true;
            }else{
                JOptionPane.showMessageDialog(null, "Gagal Update");
                return ok=false;
            }
        }
    }
    
    public String[] FindUserById(){
        if (UserLogin!=null){
            String user_id = UserLogin.get("userId");
            return modeluser.FindById(user_id);
        }
        return null;
    }
}
