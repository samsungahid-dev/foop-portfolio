import java.util.Scanner;

public class Sungahid {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        final char LBT_R = 'R';
        final char LBT_F = 'F';
        final char LBT_C = 'C';
        final double FPD_R = 20.00;
        final double FPD_F = 10.00;
        final double FPD_C = 5.00; 
        
        
        String name = sc.nextLine();
        char LBT = sc.next().charAt(0);
        int days = sc.nextInt();
        
        double ratePerDay; 
        
        if (LBT == 'R') {
            ratePerDay = FPD_R;
        }
        else if (LBT == 'F') {
            ratePerDay = FPD_F;
        }
        else {
            ratePerDay = FPD_C;
        }
        
        double fine = days * ratePerDay;
        
        String borrowing;
        
        if (fine >= 100.00){
            borrowing = "Suspended";
        }
        else {
            borrowing = "Allowed";
        }
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", days);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.printf("Borrowing: %s%n", borrowing);
        
    }
}