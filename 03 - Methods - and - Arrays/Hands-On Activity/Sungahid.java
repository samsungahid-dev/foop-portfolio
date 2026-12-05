import java.util.Scanner;

public class Sungahid{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.printf("Your favorite numbers are: %n");
        
       
        int[] number = new int [5];
        
        for (int i = 0; i < 5; i++){
            number[i] = sc.nextInt();
           System.out.printf("Number %d: %d%n", i+1, number[i]);
        }
    }
}