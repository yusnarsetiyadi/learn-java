import java.io.*;

public class latihanArray {
    public static void main(String[] args) {
        //Deklarasi
        BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in)); 
        String BacaInput = ""; 
        int JmlData,temp = 0,DataArray[]; 
 
        //Menentukan panjang array
        System.out.print("input length array : "); 
        try{ 
            BacaInput = dataIn.readLine(); 
        } catch( IOException e ){ 
            System.out.println("This Error !"); 
        } 
        JmlData = Integer.parseInt(BacaInput); 
        DataArray = new int[JmlData]; 
 
        //Membaca data dari keyboard 
        System.out.println(); 
        for (Byte i = 0;i<DataArray.length;i++){ 
            System.out.print("Indeks DataArray["+i+"] = "); 
            try{ 
                BacaInput = dataIn.readLine(); 
            } catch( IOException e ){ 
                System.out.println("Tihs Error !"); 
            } 
            DataArray[i] = Integer.parseInt(BacaInput); 
        } 
 
        //Menampilkan data dari array 
        System.out.print("\nYour Array Data: "); 
        for (int i = 0;i<DataArray.length;i++){ 
            System.out.print(DataArray[i]+", "); 
        } 

        //Menampilkan data dari array (ascending)
        System.out.print("\nby ascending: "); 
        for (int i = 0;i<DataArray.length;i++){
            for (int j = i + i;j<DataArray.length;j++){
                if(DataArray[i]>DataArray[j]){
                    temp=DataArray[i];
                    DataArray[i]=DataArray[j];
                    DataArray[j]=temp;
                }
            }
        }
        for (int i = 0;i<DataArray.length;i++){ 
            System.out.print(DataArray[i]+", "); 
        }

        //Menampilkan data dari array (descending)
        System.out.print("\nby descending: "); 
        for (int i = 0;i<DataArray.length;i++){
            for (int j = i + i;j<DataArray.length;j++){
                if(DataArray[i]<DataArray[j]){
                    temp=DataArray[i];
                    DataArray[i]=DataArray[j];
                    DataArray[j]=temp;
                }
            }
        }
        for (int i = 0;i<DataArray.length;i++){ 
            System.out.print(DataArray[i]+", "); 
        }

        //Nilai maksimal,minimal
        int max =DataArray[0];
        int min =DataArray[0];
        for (Byte i=0;i<DataArray.length;i++){
            if(DataArray[i]>max){
                max=DataArray[i];
            }else if(DataArray[i]<min){
                min=DataArray[i];
            }
        }
        System.out.print("\nvalue maksimum: "+max);
        System.out.print("\nvalue minimum: "+min);
    }
}

/*
    
Nama: Yusnar Setiyadi
NIM: 211011402186
Kelas: 04TPLE006

pseudocode:

start

1) program menentukan length array
2) input value array
3) print value array
4) sort by ascending 
5) sort by descending
6) menentukan nilai maksimum dari value array 
7) menentukan nilai minimum dari value array

deklarasi:
variabel dataIn : class java.io.BufferedReader
variabel BacaInput : String = "" 
variabel JmlData,DataArray[],temp = 0 : Integer

algoritma:
case 1:
    read (BacaInput) {diinput user}
    IOException (BacaInput)
    convert String(BacaInput) to Integer(JmlData)
    new instantiation DataArray[] = Integer(JmlData)

case 2:
    read (BacaInput) {diinput user}
    IOException (BacaInput)
    convert String(BacaInput) to add value Integer(DataArray[])

case 3:
    print (DataArray[])

case 4:
    looping DataArray[]
    If Else DataArray[] by ascending
    print by ascending (DataArray[])

case 5:
    looping DataArray[]
    If Else DataArray[] by descending
    print by descending (DataArray[])

case 6:
    looping DataArray[]
    If Else DataArray[] by descending
    print max value (DataArray[0])

case 7:
    looping DataArray[]
    If Else DataArray[] by ascending
    print min value (DataArray[0])

finish

*/