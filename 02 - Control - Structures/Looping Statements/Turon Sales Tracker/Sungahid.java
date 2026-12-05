import java.util.Scanner;

public class Sungahid{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        final int TARGET = 120;
        final double PRICE = 15.00;
        
    
        int schoolNum = sc.nextInt();
        int targetSales = 0;
        int finalPieces = 0;
    
        for (int day = 1; day <= schoolNum; day++) {
            int pieces= sc.nextInt();
            System.out.println("Day " + day + ": "+ pieces + " pieces");
            finalPieces += pieces;
            if (pieces >= TARGET) {
                targetSales++;
            }
        }
        
        double avgPieces = (double) finalPieces / schoolNum;
        double finalSales = (double) finalPieces * PRICE;
        System.out.printf("Total Pieces: %d%n", finalPieces);
        System.out.printf("Total Sales: P%.2f%n", finalSales);
        System.out.printf("Average per Day: %.2f%n",avgPieces);
        System.out.printf("Sold-Out Days: %d%n", targetSales);
    }
}