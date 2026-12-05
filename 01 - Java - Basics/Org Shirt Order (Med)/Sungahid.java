import java.util.Scanner;

public class Sungahid {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        
        final double PRICE = 285.00;
        final String SIZE_S = "Small";
        final String SIZE_M = "Medium";
        final String SIZE_L = "Large";
        final int PACK = 5;
        
        int qty = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        String size = sc.nextLine();
        char SIZE =  size.charAt(0);
        double ap = sc. nextDouble(); 
        
        int pack = qty / PACK;
        int ls = qty % PACK;
        double tc = PRICE * qty;
        double balance = tc - ap;
        int pp = (int)  (ap / tc *100);
        
        boolean fullyPaid = ap >= tc;
        
        System.out.println("Buyer: " + name);
        System.out.printf("Size: %c%n", SIZE);
        System.out.printf("Shirts: %d%n", qty);
        System.out.printf("Packs of 5: %d%n", pack);
        System.out.printf("Loose Shirts: %d%n", ls);
        System.out.printf("Total Cost: P%.2f%n", tc);
        System.out.printf("Amount paid: P%.2f%n", ap);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", pp);
        System.out.printf("Fully Paid: %b%n", fullyPaid);

        
    }
}