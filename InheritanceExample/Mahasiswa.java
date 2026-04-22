package InheritanceExample;

public class Mahasiswa {
    String nama;
    String address;
    String telp;

    public void YourData(String uname, String uaddress, String utelp){
        this.nama=uname;
        this.address=uaddress;
        this.telp=utelp;
        System.out.print("Hello "+nama+" - "+address+" - "+telp);
    }
}
