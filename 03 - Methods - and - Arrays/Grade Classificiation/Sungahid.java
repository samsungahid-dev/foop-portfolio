import java.util.Scanner;

public class Sungahid{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.printf("How many grades will you input?");
        int n = sc.nextInt(); 
        
        int[] number = new int [n];
        
        for (int i = 0; i < n; i++){
            number[i] = sc.nextInt();
            System.out.printf("Enter grade %d: %d%n", i+1, number[i]);
            
        }
        

    
        int countPass = 0;
        int countFail = 0;
        
        int count = 0;
        for (int i = 0; i < n; i++) {
          if (number[i] >= 75){
                countPass++;
            }else{
                countFail++;
            }
        }
        
        System.out.printf("%nResults:%n");
        System.out.printf("Pass: %d%n", countPass);
        System.out.printf("Fail: %d%n",countFail);
    
    }
    
}