import java.util.Scanner;

public class Sungahid {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        final double PASSINGRATE = 75.00;
        final double WWWEIGHT = 0.20;
        final double PTWEIGHT = 0.50;
        final double EXAMWEIGHT = 0.30;
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Written Work: ");
        double ww = sc.nextDouble();
        System.out.print("Performance Task: ");
        double pt = sc.nextDouble();
        double GradebeforeExam = (ww * WWWEIGHT)+(pt * PTWEIGHT);
        double ExamscoreNeeded = (PASSINGRATE - GradebeforeExam) / EXAMWEIGHT;
        double HighestpossibleGrade = (100 * EXAMWEIGHT) + GradebeforeExam;
        System.out.printf("Name: %s \nWritten Work: %.2f \nPerformance Task: %.2f \nGrade Before Exam: %.2f \nExam Score Needed: %.2f \nHighest Possible Grade: %.2f", name, ww, pt, GradebeforeExam, ExamscoreNeeded, HighestpossibleGrade);
    }
}