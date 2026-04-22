package UAS_Pemrograman1; 
 import java.util.Scanner; 
 public class Penjualan { 
    public static void main(String[] args) {         
        Scanner scan = new Scanner(System.in);         
        int Harga,Total;         String Discount; 
        System.out.println("\nInput Harga Penjualan: ");         
        Harga=scan.nextInt();         
        scan.close();         
        if (Harga>=100000){ 
            Total=Harga-(Harga*20/100); 
            Discount="20%"; 
        }else if (Harga<100000&&Harga>=50000){ 
            Total=Harga-(Harga*10/100); 
            Discount="10%"; 
        }else if (Harga<10000){ 
            Total=Harga; 
            Discount="0%"; 
        }else{ 
            Total=Harga; 
            Discount="-"; 
        } 
        System.out.println("\nDiscount yang diperoleh: "+Discount); 
        System.out.println("Total harga setelah discount: "+Total+"\n"); 
    } 
} 
