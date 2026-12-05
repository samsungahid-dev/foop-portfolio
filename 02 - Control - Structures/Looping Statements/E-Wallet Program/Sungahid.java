import java.util.Scanner;

public class Sungahid{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        
        
        double balance = sc.nextDouble();
        
        while (true) {
            
            int choice = sc.nextInt();
            
            if (choice == 1) {
                double addedAmount = sc.nextDouble();
                balance += addedAmount;
                System.out.printf("Cash In: P%.2f | Balance P%.2f%n", addedAmount, balance);
          
            }else if (choice == 2) {
                double addedAmount = sc.nextDouble();
                if (balance >= addedAmount) {
                    balance -= addedAmount;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n",addedAmount, balance);
                }else {
                    System.out.printf("Payment declined. Not enough balance.");
                }
                
            } else if (choice == 3) {
                System.out.printf("Balance: P%.2f%n", balance);
                
            } else if (choice == 4) {
                System.out.println("Thank you!");
                System.out.printf("Final Balance: P%.2f%n", balance);
                break;
                
            } else {
                System.out.println("Invalid choice.");
            }
            
        }
        
        
    }
}