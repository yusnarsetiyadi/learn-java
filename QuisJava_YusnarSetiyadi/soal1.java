//yusnar setiyadi - 211011402186

import java.io.*;
import java.util.*;

public class soal1 {
    public static void main(String[] args) {
        //deklarasi
        BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in)); 
        String str="";

        //menginputkan string
        System.out.println("\nInput your string: ");
        try{
            str = dataIn.readLine();
        }catch( IOException e ){ 
            System.out.println("This Error"); 
        }

        //menampilkan string 
        System.out.println("\nYour string: "+str+"\n");

        //menghapus simbol lainnya dan ubah ke lowercase
        String cleanedString = str.replaceAll("[^a-zA-Z ]", "").toLowerCase();

        //memisahkan lowercase per kata
        String[] words = cleanedString.split("\\s+");

        //menghitung jumlah per kata
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        //cetak jumlah per kata
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        //mencari kata yg jumlahnya banyak
        int maxCount = 0;
        for (int count : wordCount.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        //cetak kata dengan jumlah terbanyak
        System.out.println("\nMax Word: ");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() == maxCount) {
                System.out.println("- " + entry.getKey() + " : " + entry.getValue());
            }
        }
    }
}
