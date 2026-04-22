/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Random;
import javax.swing.JOptionPane;
import java.time.LocalDate;

public class helper {
    
    public static int generateNextNumber() {
        Random random = new Random();
        int randomNumber = random.nextInt();
        if (randomNumber<0){
                randomNumber=Math.abs(randomNumber);
        }
        return randomNumber;
    }
    
    public static boolean isNumeric(String strNum) {
        if (strNum == null) {
            return false;
        }
        try {
            double d = Double.parseDouble(strNum);
            return true;
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Format NIM dan Telepon harus berupa angka");
            return false;
        }
    }
    
    public static String getDateNow(){
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return currentDateTime.format(formatter);
    }
    
    public static boolean isDateValid(String date, String format) {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setLenient(false);
        try {
            Date parsedDate = sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
    
    public static boolean isDateAfterToday(String today,String tgl_pengembalian){
        LocalDate tglSaatIni = LocalDate.parse(today);
        LocalDate tglPengembalian = LocalDate.parse(tgl_pengembalian);
        return tglPengembalian.isAfter(tglSaatIni);
    }
}
