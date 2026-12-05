import java.util.Scanner;

public class Sungahid{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        
        String name = sc.nextLine();
        int firstq = sc.nextInt();
        int secondq = sc.nextInt(); 
        int thirdq = sc.nextInt();
        int fourthq = sc.nextInt();
        
        double grade = (double) (firstq + secondq + thirdq + fourthq)/4.0; 

        
        String desc; 
        if (grade >= 90) {
            desc = "Outstanding";
        } else if (grade >= 85) {
            desc = "Very Satisfactory";
        } else if (grade >= 80) {
            desc = "Satisfactory";
        } else if (grade >= 75) {
            desc = "Fairly Satisfactory";
        } else { 
            desc = "Did Not Meet Expectations";
        }
        
        String honor;
        if (grade >= 98) {
            honor = "With Highest Honors";
        } else if (grade >= 95) {
            honor = "With High Honors";
        } else if (grade >= 90) {
            honor = "With Honors";
        } else {
            honor = "None";
        }
        
        String remarks;
        if (grade >= 75) { 
            remarks = "Passed";
        } else { 
            remarks = "Failed";
        }
        

        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", grade);
        System.out.printf("Descriptor: %s%n",desc);
        System.out.printf("Remarks: %s%n", remarks);
        System.out.printf("Honor: %s%n", honor);
            
    
    }
}