package InheritanceExample;

public class Main {
    public static void main(String[] args) {
        String nama = "yusnar";
        String alamat = "tangerang";
        String telepon = "0838 sisanya kapan-kapan";
        Dosen dosen=new Dosen();

        System.out.print("\n");
        dosen.YourData(nama, alamat, telepon);
        System.out.print("\n");
    }
}
