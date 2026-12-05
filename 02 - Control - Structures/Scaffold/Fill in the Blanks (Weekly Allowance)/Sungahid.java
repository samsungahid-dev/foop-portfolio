import java.util.Scanner;

public class Sungahid{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        double weeklyAllowance = sc.nextDouble();
        
        double dailyAllowance = weeklyAllowance/5;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", weeklyAllowance);
        System.out.printf("Daily Allowance: P%.2f%n", dailyAllowance);
    }
}