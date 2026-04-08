package lesson2;

import java.util.Scanner;

public class Time {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int hours=Integer.parseInt(scan.nextLine());
        int minutes=Integer.parseInt(scan.nextLine());
        minutes+=15;
        if(minutes>=60)
        {
            hours+=1;
            minutes-=60;

        }
        if(hours>=24)
        {
            hours=0;
        }
        System.out.printf("%d:%02d%n",hours,minutes);
    }
}
