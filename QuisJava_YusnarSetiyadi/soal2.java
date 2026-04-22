//yusnar setiyadi - 211011402186

import java.text.*;
import java.util.*;

public class soal2 {
    public static void main(String[] args) {
        //deklarasi
        Scanner input = new Scanner(System.in);
        int n;

        //menginputkan nilai n
        System.out.println("Input your number: ");
        n=input.nextInt();
        input.close();

        //menampilkan pola
        int j=1,k=n;
        System.out.println("\nYour pattern number: ");
        for (int i=1;i<=n;i++){
            if (i%2!=0){
                for (int p=j;p<=k;p++){
                    System.out.print(new DecimalFormat("00").format(p)+" ");
                }
                j+=n;
                k+=n;
            }else{
                for (int p=k;p>=j;p--){
                    System.out.print(new DecimalFormat("00").format(p)+" ");
                }
                j+=n;
                k+=n;
            }
            System.out.println();
        }
    }
}
