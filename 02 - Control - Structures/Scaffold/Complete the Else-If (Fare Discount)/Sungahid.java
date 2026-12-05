import java.util.Scanner;

public class Sungahid{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        final double MINIMUM_FARE = 13.00;
        final double DISCOUNT = 0.80;


    
        char passenger = sc.next().charAt(0);
        double fare;
    
        if(passenger == 'S') {
            System.out.println("Passenger: Student");
            fare = MINIMUM_FARE * DISCOUNT;
        } else if (passenger == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = MINIMUM_FARE * DISCOUNT;
        } else if (passenger == 'P') {
            System.out.println("Passenger: PWD");
            fare = MINIMUM_FARE * DISCOUNT;
        
        } else {
            System.out.println("Passenger: Regular");
            fare = MINIMUM_FARE;
    }
    
        System.out.printf("Fare: P%.2f%n", fare);
    
        }
        
    }

    
    