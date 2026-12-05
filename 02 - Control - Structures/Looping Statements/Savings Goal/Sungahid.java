import java.util.Scanner;

public class Sungahid {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    
        
        
        
        String item = sc.nextLine();
        double price = sc.nextDouble();
        double savedAmt = sc.nextDouble();
        
        double totalperWeek = 0.00;
        int weekCounter = 0;
        
        
        
        while(totalperWeek < price){
            weekCounter++;
            totalperWeek += savedAmt;
            
           
            
            System.out.printf("Week %d: P%.2f%n", weekCounter, totalperWeek);
            
        } 
        
            double extraMoney = totalperWeek - price;
            
            System.out.printf("Item: %s%n", item);
            System.out.printf("Weeks Needed: %d%n", weekCounter);
            System.out.printf("Extra Money:P%.2f%n", extraMoney);
        }
    }
