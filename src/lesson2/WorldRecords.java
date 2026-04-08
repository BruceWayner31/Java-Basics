package lesson2;

import java.util.Scanner;

public class WorldRecords {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double seconds=Double.parseDouble(scan.nextLine());
        double meters=Double.parseDouble(scan.nextLine());
        double meterpersecond=Double.parseDouble(scan.nextLine());


        double extra = Math.floor(meters / 15) * 12.5;
        double sum=(meters*meterpersecond)+extra;
        if (seconds>sum)
        {

            System.out.printf("Yes, he succeeded! The new world record is %.2f seconds",sum);
        }
        else{
            double diff=sum-seconds;
            System.out.printf("No, he failed! He was %.2f seconds slower",diff);
        }
    }
}
