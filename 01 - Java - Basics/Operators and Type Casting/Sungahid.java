public class Sungahid{
    public static void main (String[] args){
        int totalseconds = 4000;
        int hours = totalseconds / 3600;
        int minutes = (totalseconds % 3600) / 60;
        int seconds = totalseconds % 60;
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + seconds + " sec ");
        
        double average = (double) (85 + 90 + 78) / 3;
        System.out.println("Average of 85, 90, 78 = " + average);
        
        int num = 4000;
        System.out.println("Is " + num + " even? " + (num % 2 == 0));
    }
}