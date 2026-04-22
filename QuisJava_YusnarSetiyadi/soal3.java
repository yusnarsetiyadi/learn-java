//yusnar setiyadi - 211011402186

import java.io.*;

public class soal3 {
    public static void main(String[] args) {
        //deklarasi
        BufferedReader objRead = new BufferedReader(new InputStreamReader(System.in));
        String str="";
        int upper=0,lower=0,number=0,sysmbol=0;

        //menginputkan string
        System.out.println("Input your string: ");
        try{
            str=objRead.readLine();
        }catch(IOException e){
            System.out.println("Failed");
        }

        //mencetak string
        System.out.println("Your string: "+str);

        //menentukan uppercase, lowercase, number, sysmbol
        for (int i=0;i<str.length();i++){
            char check = str.charAt(i);
            if (check>='A'&&check<='Z'){
                upper++;
            }else if(check>='a'&&check<='z'){
                lower++;
            }else if(check>='0'&&check<='9'){
                number++;
            }else{
                sysmbol++;
            }
        }

        //mencetak jumlah uppercase, lowercase, number, sysmbol
        System.out.println("Your uppercase: "+upper);
        System.out.println("Your lowercase: "+lower);
        System.out.println("Your number: "+number);
        System.out.println("Your symbol: "+sysmbol);
    }
}
