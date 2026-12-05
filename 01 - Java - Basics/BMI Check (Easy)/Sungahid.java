import java.util.Scanner;

public class Sungahid {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        final double BMI_MIN = 18.5;
        final double BMI_MAX = 24.9;
        
        
        String name = sc.nextLine();
        double Wk = sc.nextDouble();
        double Hm = sc.nextDouble() / 100.0;
        
        double BMI = Wk / (Hm * Hm);
        boolean normal = BMI >= BMI_MIN && BMI < BMI_MAX;
        
        System.out.println("Name: " + name);
        System.out.printf("Weight: %.2f kg%n", Wk);
        System.out.printf("Height: %.2f m%n", Hm);
        System.out.printf("BMI: %.2f%n", BMI);
        System.out.println("Normal BMI: " + normal);
        

    }
}