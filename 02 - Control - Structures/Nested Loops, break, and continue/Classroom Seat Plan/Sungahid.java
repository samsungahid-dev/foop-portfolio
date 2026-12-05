import java.util.Scanner;

public class Sungahid{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        
        int seat = 1;
        
        for (int row = 1; row <= rows;) {
                 System.out.printf("Row %d: ", row++);
                 
            for (int col = 1; col <= columns; col++) {
                 System.out.printf("%4d", seat++);
            }
            
            System.out.println();
            
        }
            
            int totalSeats = (rows*columns);
            
            System.out.println("Total Seats: " + totalSeats);
        
    }
}