import java.util.Scanner;

public class Sungahid {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        
        final double BF = 30.00;
        final double EF = 150.00;
        final double CG = 1500.00;
        
        String lname = sc.nextLine();
        int qty = sc.nextInt();
        int tt = sc.nextInt();
        double b = sc.nextDouble();
        
        double Bf = (BF * 2) * qty;
        double Ef = EF * qty;
        double Cg = CG;
        double tc = Bf + Ef + Cg;
        double pp = tc / qty;
        
        int hours = tt / 60;
        int minutes = tt % 60;
        
        boolean Wb = b >= pp;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", lname);
        System.out.printf("Group Size: %d%n", qty);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", Bf);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", Ef);
        System.out.printf("%-14s%12.2f%n", "Cottage", Cg);
        System.out.printf("%-14s%12.2f%n", "Total",  tc);
        System.out.printf("%-14s%12.2f%n", "Per Person", pp);
        System.out.printf("Travel Time: %d hr %d min%n", hours, minutes);
        System.out.printf("Within Budget: %b%n", Wb);


    }
}
