package latihanJava;

public class conditionalOperator {
    public static void main(String[] args) {
        String status = ""; 
 int grade = 80; 
 //mendapatkan status pelajar 
 status = (grade >= 60)?"Passed":"Fail"; 
 //print status 
 System.out.println( status ); 

 int score = 0; 
 char answer = 'a'; 
 score = (answer == 'a') ? 10 : 0; 
 System.out.println("Score = " + score );
    }
}
