import java. util. Scanner; 

public class Sungahid{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        final int GOAL = 10000;
        
        int numDays = sc.nextInt();
        int goalDays = 0;
        int total = 0;
        
        for (int day = 1; day <= numDays; day++) {
            int steps = sc.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
            if (steps >= GOAL) {
                goalDays++;
        }
        
    }
    
        double avgSteps = (double) total/numDays; 
        
        System.out.printf("Total Steps: %d%n", total);
        System.out.printf("Average Steps: %.2f%n", avgSteps);
        System.out.printf("Days Goal Reached: %d%n", goalDays);
        
    }
}