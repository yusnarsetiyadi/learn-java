package app;




import java.util.HashMap;
import view.formUtama;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class main {
    final static formUtama formutama = new formUtama();
    public static HashMap<String, String> UserLogin = new HashMap<String, String>();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        UserLogin.put("userLogin", "n");
        formutama.setVisible(true);
    }
}
