package contohSoalUts;

import java.util.Scanner;

public class soal2 {
    public static void main(String[] args) {
        Scanner objScan= new Scanner(System.in);
        int digitNim;
        String tipe;
        System.out.println("Input Digit NIM: ");
        digitNim=objScan.nextInt();
        objScan.close();

        if (digitNim%2==0){
            tipe="genap";
        }else{
            tipe="ganjil";
        }

        System.out.println("Digit NIM anda: "+tipe);
        System.out.println("Pengulangan angka: ");
        for (int i=digitNim;i>=1;i-=2){
            System.out.print(i+" ");
        }
    }
}
