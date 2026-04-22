package contohSoalUts;

import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner objScan = new Scanner(System.in);
        int harga,jumlah, digitNim=18,hargaSebelumDiskon=0, hargaSetelahDiskon=0;
        String diskon;

        System.out.println("Masukkan harga barang: ");
        harga=objScan.nextInt();
        System.out.println("Masukkan jumlah barang: ");
        jumlah=objScan.nextInt();
        objScan.close();

        hargaSebelumDiskon=harga*jumlah;
        if (jumlah>digitNim){
            diskon="10%";
            hargaSetelahDiskon=hargaSebelumDiskon-(hargaSebelumDiskon*10/100);
        }else if(jumlah<digitNim){
            diskon="5%";
            hargaSetelahDiskon=hargaSebelumDiskon-(hargaSebelumDiskon*5/100);
        }else{
            diskon="-";
            hargaSetelahDiskon=hargaSebelumDiskon;
        }

        System.out.println("\nTotal pembelian:");
        System.out.println("Harga barang: "+harga);
        System.out.println("Jumlah barang: "+jumlah);
        System.out.println("Diskon: "+diskon);
        System.out.println("Total sebelum diskon: "+hargaSebelumDiskon);
        System.out.println("Total bayar: "+hargaSetelahDiskon);
    }
}
