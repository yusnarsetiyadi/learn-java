import java.util.Scanner;

public class StudentRecord {
    public String name;
    public String address;

    public StudentRecord(){
        this("yusnar","tangerang");
    }
    public StudentRecord(String name, String address){
        this.name=name;
        this.address=address;
    }
    public static void main(String[] args) {
        Scanner dataIn = new Scanner(System.in);
        StudentRecord data=new StudentRecord();
        System.out.print("Hello "+data.name+", are you from "+data.address+"? ");
        dataIn.next();
        System.out.print("Wellcome in Java Programming Language");
        dataIn.close();
    }
}
