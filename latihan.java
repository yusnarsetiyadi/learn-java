public class latihan {
    public static void main(String[] args) {
        // cetak data
        String S[]={"Badu","Iyem","Yanto","Roni","Lufi","Sukma","Herna","Wanto"};
        System.out.print("\nData dalam stack: \n");
        for(int i=0;i<S.length;i++){
            System.out.println(S[i]);
        }

        // cetak jumlah data
        System.out.println("\nJumlah elemen dalam stack: "+S.length);

        // cetak elemen paling atas
        System.out.println("\nElemen paling atas: "+S[0]);

        // cetak elemen paling bawah
        System.out.println("\nElemen paling bawah: "+S[7]+"\n");
    }
}
