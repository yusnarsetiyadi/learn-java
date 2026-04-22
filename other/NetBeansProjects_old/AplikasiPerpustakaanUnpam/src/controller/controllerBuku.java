/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import model.modelBuku;

public class controllerBuku {
    private final modelBuku modelbuku = new modelBuku();
    
    public ResultSet GetAllWithSearch(javax.swing.JTextField nama,javax.swing.JTextField penerbit,javax.swing.JTextField penulis){
        ResultSet result = modelbuku.GetAllWithSearch(nama.getText(), penerbit.getText(), penulis.getText());
        return result;
    }
    
    public ResultSet GetAllWithSearchBukuNama(javax.swing.JTextField nama){
        ResultSet result = modelbuku.GetAllWithSearchBukuNamaOnly(nama.getText());
        return result;
    }
    
    public ResultSet GetAll(){
        ResultSet result = modelbuku.GetAll();
        return result;
    }
}
