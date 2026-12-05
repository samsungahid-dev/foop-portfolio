import java.util.Scanner; 

public class Sungahid{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
       
        int mN = sc.nextInt();
        int quantity = sc.nextInt();
        
        String meal = "";
        double price = 0.00;
        
        
        switch (mN) {
            case 1: 
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3: 
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4: 
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default: 
                System.out.println("Invalid meal number.");
                return;
        }
        
        double totalPrice = price * quantity; 
        
      
        
        System.out.printf("Meal: %s%n", meal);
        System.out.printf("Price: P%.2f%n", price);
        System.out.printf("Quantity: %d%n", quantity);
        System.out.printf("Total: P%.2f%n", totalPrice);
    }
}